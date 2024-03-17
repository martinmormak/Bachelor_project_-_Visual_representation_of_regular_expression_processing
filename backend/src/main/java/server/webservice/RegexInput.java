package server.webservice;

import gramatics.ModifiedRegexParser;
import gramatics.NormalRegexParser;
import graph.Graph;
import graph.Node;
import helpClasses.NodeWithInt;
import nodes.RegexNode;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import transitionFunction.TransitionTable;

import java.io.File;
import fileControllers.FileHandler;
import java.io.StringReader;


@RestController
@RequestMapping("/api/input")
public class RegexInput {
    private RegexNode regexNode;
    private String annotationType;

    @PostMapping("/validate/{value}")
    public ResponseEntity<String> validateInput(@PathVariable String value) {
        if(value==null){
            return new ResponseEntity<>("Input is empty", HttpStatus.BAD_REQUEST);
        }
        NormalRegexParser normalRegexParser = new NormalRegexParser(new StringReader(value));
        ModifiedRegexParser modifiedRegexParser = new ModifiedRegexParser(new StringReader(value));
        try {
            regexNode = normalRegexParser.input();
            annotationType = "normal";
        }catch (Exception e1){
            try {
                regexNode = modifiedRegexParser.input();
                annotationType = "modified";
            }catch (Exception e2){
                regexNode=null;
                annotationType = null;
                return new ResponseEntity<>("Input is not valid", HttpStatus.BAD_REQUEST);
            }catch (Error e2){
                regexNode=null;
                annotationType = null;
                return new ResponseEntity<>("Input is not valid", HttpStatus.BAD_REQUEST);
            }
        }catch (Error e1){
            try {
                regexNode = modifiedRegexParser.input();
                annotationType = "modified";
            }catch (Exception e2){
                regexNode=null;
                annotationType = null;
                return new ResponseEntity<>("Input is not valid", HttpStatus.BAD_REQUEST);
            }catch (Error e2){
                regexNode=null;
                annotationType = null;
                return new ResponseEntity<>("Input is not valid", HttpStatus.BAD_REQUEST);
            }
        }
        if(regexNode!=null) {
            int coordinateX = 50;
            int coordinateY = 50;
            Graph graph = new Graph();
            Node start = graph.addNode("start", coordinateX, coordinateY,"empty");
            NodeWithInt previousNode = regexNode.createGraph(graph, new NodeWithInt(start, coordinateX + 50), coordinateY, false);
            Node end = graph.addNode("end", previousNode.getCoordinateX(), coordinateY,"empty");
            graph.addEdge(previousNode.getNode(), end);

            /*String graphString = graph.toString();
            String filePath = "C:/Users/marti/Desktop/elements.js";

            try {
                BufferedWriter writer = new BufferedWriter(new FileWriter(filePath));
                writer.write(graphString);
                writer.close();
                System.out.println("Text has been written to the file.");
            } catch (IOException e) {
                System.out.println("An error occurred while writing to the file: " + e.getMessage());
            }*/
        }
        return new ResponseEntity<>("Input is valid", HttpStatus.OK);
    }

    @GetMapping("/graph")
    public String getGraph() {
        RegexNode clonedRegexNode = regexNode.clone();
        if(clonedRegexNode!=null){
            boolean wasChanged = true;
            while (wasChanged) {
                wasChanged = clonedRegexNode.minimize();
                if (wasChanged) {
                    clonedRegexNode.convert();
                } else {
                    wasChanged = clonedRegexNode.convert();
                }
            }
            int coordinateX = 50;
            int coordinateY = 50;
            Graph graph = new Graph();
            Node start = graph.addNode("start", coordinateX, coordinateY,"empty");
            NodeWithInt previousNode = clonedRegexNode.createGraph(graph, new NodeWithInt(start, coordinateX + 50), coordinateY, false);
            Node end = graph.addNode("end", previousNode.getCoordinateX(), coordinateY,"empty");
            graph.addEdge(previousNode.getNode(), end);
            //System.out.println(graph.toJSON());
            return graph.toJSON();
        }
        return null;
    }

    @GetMapping("/alternative")
    public String getAlternativeForm() {
        RegexNode clonedRegexNode = regexNode.clone();
        if(clonedRegexNode!=null){
            boolean wasChanged = true;
            while (wasChanged) {
                wasChanged = clonedRegexNode.convert();
            }
            if(this.annotationType.equals("normal")){
                return clonedRegexNode.modifiedToString();
            } else if (this.annotationType.equals("modified")) {
                return clonedRegexNode.normalToString();
            }
            return null;
        }
        return null;
    }

    @GetMapping("/minimal")
    public String getMinimalForm() {
        RegexNode clonedRegexNode = regexNode.clone();
        if(clonedRegexNode!=null){
            boolean wasChanged = true;
            while (wasChanged) {
                wasChanged = clonedRegexNode.minimize();
                if (wasChanged) {
                    clonedRegexNode.convert();
                } else {
                    wasChanged = clonedRegexNode.convert();
                }
            }
            if(this.annotationType.equals("normal") && !regexNode.normalToString().equals(clonedRegexNode.normalToString())){
                return clonedRegexNode.normalToString();
            } else if (this.annotationType.equals("modified") && !regexNode.modifiedToString().equals(clonedRegexNode.modifiedToString())) {
                return clonedRegexNode.modifiedToString();
            }
            return null;
        }
        return null;
    }

    @GetMapping("/functions")
    public String getFunctions(){
        if(regexNode!=null){
            TransitionTable transitionTable=new TransitionTable(regexNode);
            return transitionTable.functionsToJSON();
        }
        return null;
    }

    @GetMapping("/table")
    public String getTable(){
        if(regexNode!=null){
            TransitionTable transitionTable=new TransitionTable(regexNode);
            return transitionTable.tableToJSON();
        }
        return null;
    }

    @GetMapping("/c-code")
    public ResponseEntity<FileSystemResource> getCCode(){
        if(regexNode!=null){
            TransitionTable transitionTable=new TransitionTable(regexNode);
            String fileName = System.getProperty("user.dir")+"/code/c/generated_code.c";
            transitionTable.tableToCFile(fileName);

            File file = new File(fileName);

            HttpHeaders headers = new HttpHeaders();
            headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + file.getName());

            return ResponseEntity
                    .ok()
                    .headers(headers)
                    .contentLength(file.length())
                    .contentType(MediaType.parseMediaType("application/octet-stream"))
                    .body(new FileSystemResource(file));
        }
        return null;
    }

    @GetMapping("/py-code")
    public ResponseEntity<FileSystemResource> getPythonCode(){
        if(regexNode!=null){
            TransitionTable transitionTable=new TransitionTable(regexNode);
            String fileName = System.getProperty("user.dir")+"/code/python/generated_code.py";
            transitionTable.tableToPythonFile(fileName);

            File file = new File(fileName);

            HttpHeaders headers = new HttpHeaders();
            headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + file.getName());

            return ResponseEntity
                    .ok()
                    .headers(headers)
                    .contentLength(file.length())
                    .contentType(MediaType.parseMediaType("application/octet-stream"))
                    .body(new FileSystemResource(file));
        }
        return null;
    }

    @GetMapping("/java-package")
    public ResponseEntity<FileSystemResource> getJavaPackage() {
        if (regexNode != null) {

            TransitionTable transitionTable=new TransitionTable(regexNode);
            String directory = System.getProperty("user.dir")+"/code/java/";
            transitionTable.tableToJavaFile(directory);

            // Zip the generated files
            String zipFileName = "/path/to/your/generated/code/generated_package.zip";
            FileHandler.zipDirectory(directory, zipFileName);

            File zipFile = new File(zipFileName);

            HttpHeaders headers = new HttpHeaders();
            headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + zipFile.getName());

            return ResponseEntity
                    .ok()
                    .headers(headers)
                    .contentLength(zipFile.length())
                    .contentType(MediaType.parseMediaType("application/zip"))
                    .body(new FileSystemResource(zipFile));
        }
        return null;
    }
}
