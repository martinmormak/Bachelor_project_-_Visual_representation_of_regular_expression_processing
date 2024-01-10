package transitionFinction;

import nodes.RegexNode;

import java.util.ArrayList;
import java.util.List;

public class TransitionTable {
    List<Character> listOfCharacters;
    List<RegexNode> listOfStates;
    ArrayList<ArrayList<Integer>> table;

    public TransitionTable(RegexNode regexNode){
        regexNode.setRoot();
        listOfCharacters = new ArrayList<>();
        listOfStates = new ArrayList<>();
        table = new ArrayList<>();
        RegexNode originalNode = regexNode.clone();
        boolean wasChanged;
        do {
            wasChanged=originalNode.reverseConvert();
        }while (wasChanged);
        System.out.println(originalNode.normalToString());
        for (Character character : originalNode.normalToString().toCharArray()){
            if(character!='|'&&character!='*'&&character!='+'&character!='?'&&character!='('&character!=')'){
                if(!listOfCharacters.contains(character)){
                    listOfCharacters.add(character);
                }
            }
        }
        RegexNode q0 = originalNode.clone();
        boolean overflow = q0.addTokens();
        if(overflow){
            q0.addTokenToTheEnd();
        }
        listOfStates.add(q0);
        for(int index = 0; index < listOfStates.size(); index++) {
            table.add(new ArrayList<>());
            for (int j = 0; j < listOfCharacters.size(); j++) {
                table.get(index).add(-1);
            }
            RegexNode q = listOfStates.get(index);
            int characterIndex=0;
            for (Character character : listOfCharacters) {
                RegexNode newNode = originalNode.clone();
                RegexNode stateForExpand = q.clone();
                overflow = stateForExpand.getFunction(character, newNode);
                if(overflow){
                    newNode.addTokenToTheEnd();
                }
                if (!originalNode.isSame(originalNode, newNode)) {
                    boolean wasFounded = false;
                    int function=0;
                    for (RegexNode state : listOfStates) {
                        if (state.isSame(state, newNode)) {
                            function = listOfStates.indexOf(state);
                            //String newState = 'q' + String.valueOf(listOfStates.indexOf(state));
                            wasFounded = true;
                            break;
                        }
                    }
                    if (!wasFounded) {
                        listOfStates.add(newNode);
                        function = listOfStates.size()-1;
                    }
                    table.get(index).set(characterIndex, function);
                }
                characterIndex++;
            }
        }
        /*for(int index = 0; index < listOfStates.size(); index++) {
            RegexNode q = listOfStates.get(index);
            System.out.println('q'+String.valueOf(index)+':'+q);
            //System.out.println('q'+String.valueOf(index)+':'+q.modifiedToString());
        }
        //System.out.println(table);
        System.out.println(this);*/
    }

    public String functionsToJSON() {
        for(int index = 0; index < listOfStates.size(); index++) {
            RegexNode q = listOfStates.get(index);
            System.out.println('q'+String.valueOf(index)+':'+q);
            //System.out.println('q'+String.valueOf(index)+':'+q.modifiedToString());
        }
        String string="{\n"+listOfStates.get(0).normalToString()+" = q0,\n";
        for(int index=0; index<listOfStates.size();index++){
            int idx=0;
            for (int stateIndex: table.get(index)){
                if(stateIndex!=-1){
                    string=string+"δ(q"+index+','+listOfCharacters.get(idx)+") = "+listOfStates.get(stateIndex).functionToString()+" = q"+stateIndex;
                }else {
                    string=string+"δ(q"+index+','+listOfCharacters.get(idx)+") = ⊥";
                }
                if(idx!=listOfCharacters.size()-1||index!=listOfStates.size()-1) {
                    string = string + ",\n";
                }else {
                    string = string + "\n";
                }
                idx++;
            }
        }
        string=string+"}";
        return string;
    }

    public String tableToJSON() {
        String string="{\n\"transitions\": [";
        for(int index=0; index<listOfStates.size();index++){
            string=string+"{\n\"state\": \"q"+index+"\"\n\"transitions\": {";
            int idx=0;
            for (int stateIndex: table.get(index)){
                string=string+"\n\""+listOfCharacters.get(idx)+"\": {\n\"id\": \"q"+index+listOfCharacters.get(idx)+"-cell\",\n\"nexState\": ";
                if(stateIndex!=-1){
                    string=string+"\"q"+stateIndex+"\"";
                }else {
                    string=string+"\"⊥\"";
                }
                if(idx!=listOfCharacters.size()-1) {
                    string = string + "\n},";
                }else {
                    string = string + "\n}";
                }
                idx++;
            }
            if(index!=listOfStates.size()-1) {
                string=string+"\n}\n},";
            }else {
                string=string+"\n}\n}";
            }
        }
        string=string + "\n]\n}";
        return string;
    }

    @Override
    public String toString() {
        String string="  ";
        for(Character character:this.listOfCharacters){
            string=string+"| "+character+" ";
        }
        for(int index=0; index<listOfStates.size();index++){
            string=string+"\nq"+index;
            for (int stateIndex: table.get(index)){
                if(stateIndex!=-1){
                    string=string+"|q"+stateIndex+' ';
                }else {
                    string=string+"| ⊥ ";
                }
            }
        }
        return string;
    }
}
