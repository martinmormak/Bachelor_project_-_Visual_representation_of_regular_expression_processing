package transitionFunction;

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
        for(int index = 0; index < listOfStates.size(); index++) {
            RegexNode q = listOfStates.get(index);
            System.out.println('q'+String.valueOf(index)+':'+q);
            //System.out.println('q'+String.valueOf(index)+':'+q.modifiedToString());
        }
        //System.out.println(table);
        System.out.println(this);
    }

    public String functionsToJSON() {
        String string="[\n{\"state\": null, \"input\": null, \"nextState\": \"0\", \"value\": \""+listOfStates.get(0).functionToString()+"\"}";
        for(int index=0; index<listOfStates.size();index++){
            int idx=0;
            for (int stateIndex: table.get(index)){
                if(stateIndex!=-1){
                    string=string+",\n{\"state\": \""+index+"\", \"input\": \""+listOfCharacters.get(idx)+"\", \"nextState\": \""+stateIndex+"\", \"value\": \""+listOfStates.get(stateIndex).functionToString()+"\"}";
                }else {
                    string=string+",\n{\"state\": \""+index+"\", \"input\": \""+listOfCharacters.get(idx)+"\", \"nextState\": null, \"value\": \"⊥\"}";
                }
                idx++;
            }
        }
        string=string+"\n]";
        return string;
    }

    public String tableToJSON() {
        /*String string="{\n\"transitions\": [\n";
        for(int index=0; index<listOfStates.size();index++){
            string=string+"{\n\"state\": \"q"+index+"\",\n\"transitions\": {";
            int idx=0;
            for (int stateIndex: table.get(index)){
                string=string+"\n\""+listOfCharacters.get(idx)+"\": {\n\"id\": \"q"+index+listOfCharacters.get(idx)+"-cell\",\n\"nextState\": ";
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
                string=string+"\n}\n},\n";
            }else {
                string=string+"\n}\n}";
            }
        }
        string=string + "\n]\n}";
        return string;*/
        String string="[";
        for(int index=0; index<listOfStates.size();index++){
            int idx=0;
            for (int stateIndex: table.get(index)){
                string=string+"\n{\"id\": \"q"+index+listOfCharacters.get(idx)+"-cell\",\"value\": ";
                if(stateIndex!=-1){
                    string=string+"\"q"+stateIndex+"\"";
                }else {
                    string=string+"\"⊥\"";
                }
                string = string + "},";
                idx++;
            }
        }
        string=string.substring(0,string.length()-1);
        string=string + "\n]";
        return string;
    }

    public String tableToCFile(){
        String string = "#include <stdio.h>\n#include <string.h>\n\nint state;\nint end;";
        for(int index=0; index<listOfStates.size();index++){
            boolean isFirst=true;
            string=string+"\n\nvoid q"+index+" (char c){\n\t";
            int idx=0;
            for (int stateIndex: table.get(index)){
                if(stateIndex!=-1){
                    isFirst=false;
                    string=string+
                            "if(c=='"+listOfCharacters.get(idx)+"'){\n" +
                            "\t\tstate="+stateIndex+";\n" +
                            "\t}else ";
                }
                idx++;
            }
            if(isFirst) {
                string = string +
                        "\tstate=-1;\n" +
                        "}";
            }else {
                string = string +
                        "{\n" +
                        "\t\tstate=-1;\n" +
                        "\t}\n" +
                        "}";
            }
        }
        //add parser
        string=string+
                "\n\nint parser(char s[]){\n" +
                "\tstate=0;\n" +
                "\tend=-1;\n" +
                "\tfor(size_t i=0;i<strlen(s);i++){\n" +
                "\t\tchar c=s[i];\n" +
                "\t\tswitch(state){\n";
        for(int index=0; index<listOfStates.size();index++) {
            string=string+
                    "\t\t\tcase "+index+":{\n";
            if(listOfStates.get(index).functionToString().charAt(listOfStates.get(index).functionToString().length()-1)=='.'){
                string=string+
                        "\t\t\t\tend=i;\n";
            }
            string=string+
                    "\t\t\t\tq"+index+"(c);\n" +
                    "\t\t\t\tbreak;\n" +
                    "\t\t\t}\n";
        }
        string=string+
                "\t\t\tcase -1:{\n" +
                "\t\t\t\treturn end;\n" +
                "\t\t\t}\n" +
                "\t\t\tdefault:{\n" +
                "\t\t\t\tbreak;\n" +
                "\t\t\t}\n" +
                "\t\t}\n" +
                "\t}\n" +
                "\treturn end;\n" +
                "}";
        //add parseString
        string=string+
                "\n\nint parseString(char inputString[]){\n" +
                "\tsize_t length=strlen(inputString);\n" +
                "\tint countParsedString=0;\n" +
                "\tfor(size_t i=0;i<length;){\n" +
                "\t\tchar substring[length - i + 1];\n" +
                "\t\tstrcpy(substring, &inputString[i]);\n" +
                "\t\tint idx=parser(substring);\n" +
                "\t\tif(idx!=-1){\n" +
                "\t\t\tprintf(\"Next parsed string [%lld;%lld]: \",i+1,i+idx);\n" +
                "\t\t\tfor(int x=0;x<idx;x++){\n" +
                "\t\t\t\tprintf(\"%c\",substring[x]);\n" +
                "\t\t\t}\n" +
                "\t\t\tprintf(\"\\n\");\n" +
                "\t\t\tcountParsedString++;\n" +
                "\t\t\ti=i+idx;\n" +
                "\t\t}else{\n" +
                "\t\t\ti=i+1;\n" +
                "\t\t}\n" +
                "\t\tstate=0;\n" +
                "\t}\n" +
                "\t//printf(\"%d\\n\",countParsedString);\n" +
                "\treturn countParsedString;\n" +
                "}";
        //add main
        string=string+
                "\n\nint main(){\n" +
                "\tprintf(\"Enter your input string: \");\n" +
                "\tchar inputString[1000];\n" +
                "\tfgets(inputString,1000,stdin);\n" +
                "\tint countParsedString=parseString(inputString);\n" +
                "\tif(countParsedString!=0) {\n" +
                "\t\tprintf(\"I found %d parsed strings from your input string.\\n\", countParsedString);\n" +
                "\t} else{\n" +
                "\t\tprintf(\"I don't found parse string from your input string.\\n\");\n" +
                "\t}\n" +
                "\treturn 0;\n" +
                "}";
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
