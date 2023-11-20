package graph;

import java.util.LinkedList;

public class Graph {
    private LinkedList<Node> nodes;
    private LinkedList<Edge> edges;

    public Graph() {
        this.nodes=new LinkedList<>();
        this.edges=new LinkedList<>();
    }
    public Node addNode(String identifier, int coordinateX, int coordinateY) {
        return addNode(identifier,coordinateX,coordinateY,"terminal");
    }
    public Node addNode(String identifier,int coordinateX, int coordinateY, String flag){
        boolean found = false;
        //String baseId = identifier.replaceAll("\\d", ""); // Extract the base identifier without the number part
        int max = 0;

        for (Node node : nodes) {
            String nodeId = node.getId();
            if (nodeId.matches("^" + identifier + "\\d*$")) {
                found = true;
                String numPart = nodeId.replaceAll("\\D", ""); // Extract the number part
                if (!numPart.isEmpty()) {
                    int num = Integer.parseInt(numPart);
                    if (num > max) {
                        max = num;
                    }
                }
            }
        }
        if(isInteger(identifier)){
            int number=Integer.parseInt(identifier);
            max=max-number*10;
        }
        Node node;
        if (found) {
            node = new Node(identifier + (max + 1),coordinateX,coordinateY,flag);
            nodes.add(node);
        } else {
            node = new Node(identifier + 1,coordinateX,coordinateY,flag);
            nodes.add(node);
        }
        return node;
    }

    private boolean isInteger(String s) {
        try {
            Integer.parseInt(s);
        } catch(NumberFormatException e) {
            return false;
        } catch(NullPointerException e) {
            return false;
        }
        return true;
    }
    public void addEdge(Node sourceNode,Node targetNode){
        String id = sourceNode.getId()+targetNode.getId();
        for (Edge edge : edges) {
            if(edge.getId().equals(id)){
                return;
            }
        }
        String flag="normal";
        if(sourceNode.getFlag()=="empty"){
            String sourceFlag = sourceNode.getId();
            String targetFlag = targetNode.getId();
            if(targetNode.getFlag()=="empty"){
                int sourceStartIndexNormal = sourceFlag.indexOf("Start");
                int targetEndIndexNormal = targetFlag.indexOf("End");
                int sourceStartIndexAlternative = sourceFlag.indexOf("End");
                int targetEndIndexAlternative = targetFlag.indexOf("Start");

                if (sourceStartIndexNormal != -1 && targetEndIndexNormal != -1) {
                    String sourceContent = sourceFlag.substring(0, sourceStartIndexNormal);
                    String targetContent = targetFlag.substring(0, targetEndIndexNormal);

                    String sourceNumber = sourceFlag.substring(sourceStartIndexNormal + 5);
                    String targetNumber = targetFlag.substring(targetEndIndexNormal + 3);

                    if (sourceContent.equals(targetContent) && sourceNumber.equals(targetNumber)) {
                        flag = "bothEmptyWithoutArrow";
                    }else {
                        flag = "bothEmpty";
                    }
                }else if (sourceStartIndexAlternative != -1 && targetEndIndexAlternative  != -1) {
                    String sourceContent = sourceFlag.substring(0, sourceStartIndexAlternative );
                    String targetContent = targetFlag.substring(0, targetEndIndexAlternative );

                    String sourceNumber = sourceFlag.substring(sourceStartIndexAlternative  + 3);
                    String targetNumber = targetFlag.substring(targetEndIndexAlternative  + 5);

                    if (sourceContent.equals(targetContent) && sourceNumber.equals(targetNumber)) {
                        flag = "bothEmptyWithoutArrow";
                    }else {
                        flag = "bothEmpty";
                    }
                }else if(sourceNode.getId().indexOf("start")!=-1) {
                    flag = "bothEmptyWithoutArrow";
                }else {
                    flag = "bothEmpty";
                }
            }else{
                flag="sourceEmpty";
            }
        }else if(targetNode.getFlag()=="empty") {
            int sourceStartIndex = targetNode.getId().indexOf("end");
            if(sourceNode.getCoordinateY()== targetNode.getCoordinateY() && sourceStartIndex==-1){
                flag = "targetEmptyWithoutArrow";
            }else {
                flag = "targetEmpty";
            }
        }
        Edge edge = new Edge(sourceNode, targetNode,flag);
        this.edges.add(edge);
    }

    @Override
    public String toString() {
        String string="export const elements = [";
        //String string="[";
        for(Node node:this.nodes){
            string=string+node.toString();
        }
        for(Edge edge:this.edges){
            string=string+edge.toString();
        }
        string=string+"\n];";
        return string;
    }


    public String toJSON() {
        //String string="export const elements = [";
        String string="[";
        for(Node node:this.nodes){
            string=string+node.toJSON();
        }
        for(Edge edge:this.edges){
            string=string+edge.toJSON();
        }
        string=string.substring(0, string.length() - 2) + "]";
        return string;
    }
}
