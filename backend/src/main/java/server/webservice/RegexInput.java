package server.webservice;

import gramatics.ModifiedRegexParser;
import gramatics.NormalRegexParser;
import graph.Graph;
import graph.Node;
import helpClasses.NodeWithInt;
import helpClasses.RegexNodeWithString;
import nodes.RegexNode;
import nodes.RegexNodeGenerator;
import notification.EmailSender;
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

    private RegexNodeWithString createTree (String value){
        RegexNode regexNode;
        String annotationType;
        if(value==null){
            return null;
        }
        NormalRegexParser normalRegexParser = new NormalRegexParser(new StringReader(value));
        ModifiedRegexParser modifiedRegexParser = new ModifiedRegexParser(new StringReader(value));
        try {
            regexNode = normalRegexParser.input();
            annotationType = "normal";
        }catch (Exception | Error e1){
            try {
                regexNode = modifiedRegexParser.input();
                annotationType = "modified";
            }catch (Exception | Error e2){
                return null;
            }
        }
        return new RegexNodeWithString(regexNode,annotationType);
    }

    @PostMapping("/validate/{value}")
    public ResponseEntity<String> validateInput(@PathVariable String value) {
        try {
            if (value == null) {
                return new ResponseEntity<>("Input is empty", HttpStatus.BAD_REQUEST);
            }
            RegexNodeWithString regexNodeWithInt = createTree(value);
            if (regexNodeWithInt == null) {
                return new ResponseEntity<>("Input is not valid", HttpStatus.BAD_REQUEST);
            }
            if (regexNodeWithInt.getRegexNode() != null) {
                int coordinateX = 50;
                int coordinateY = 50;
                Graph graph = new Graph();
                Node start = graph.addNode("start", coordinateX, coordinateY, "empty");
                NodeWithInt previousNode = regexNodeWithInt.getRegexNode().createGraph(graph, new NodeWithInt(start, coordinateX + 50), coordinateY, false);
                Node end = graph.addNode("end", previousNode.getCoordinateX(), coordinateY, "empty");
                graph.addEdge(previousNode.getNode(), end);
            }
            return new ResponseEntity<>("Input is valid", HttpStatus.OK);
        } catch (Exception e) {
            EmailSender.sendEmail(value,"validateInput", "RegexInput", e.getMessage());
            return new ResponseEntity<>("Input is not valid", HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/generate/{numCharacters}/{length}/{modified}/{acceptCluster}/{acceptAlternative}/{acceptVolume}/{acceptTransitive}/{acceptRepeat}")
    public String generateRegex(@PathVariable int numCharacters, @PathVariable int length, @PathVariable boolean modified, @PathVariable boolean acceptCluster, @PathVariable boolean acceptAlternative, @PathVariable boolean acceptVolume, @PathVariable boolean acceptTransitive, @PathVariable boolean acceptRepeat) {
        try {
            if (numCharacters == 0 || length == 0) {
                return null;
            }
            RegexNodeGenerator regexNodeGenerator = new RegexNodeGenerator();
            RegexNode regexNode = regexNodeGenerator.generateRandomRegex(numCharacters, length, acceptCluster, acceptAlternative, acceptVolume, acceptTransitive, acceptRepeat);
            if (regexNode != null) {
                boolean wasChanged = true;
                while (wasChanged) {
                    wasChanged = regexNode.minimize();
                    if (wasChanged) {
                        regexNode.convert();
                    } else {
                        wasChanged = regexNode.convert();
                    }
                }
                if (modified) {
                    return regexNode.modifiedToString();
                } else {
                    return regexNode.normalToString();
                }
            }
            return null;
        } catch (Exception e) {
            EmailSender.sendEmail("numCharacters: " + numCharacters + " length: " + length + " modified: " + modified + " acceptCluster: " + acceptCluster + " acceptAlternative: " + acceptAlternative + " acceptVolume: " + acceptVolume + " acceptTransitive: " + acceptTransitive + " acceptRepeat: " + acceptRepeat,"generateRegex", "RegexInput", e.getMessage());
            return null;
        }
    }

    @GetMapping("/graph/{value}")
    public String getGraph(@PathVariable String value) {
        try {
            RegexNodeWithString regexNodeWithInt = createTree(value);
            if (regexNodeWithInt == null) {
                return null;
            }
            if (regexNodeWithInt.getRegexNode() != null) {
                boolean wasChanged = true;
                while (wasChanged) {
                    wasChanged = regexNodeWithInt.getRegexNode().minimize();
                    if (wasChanged) {
                        regexNodeWithInt.getRegexNode().convert();
                    } else {
                        wasChanged = regexNodeWithInt.getRegexNode().convert();
                    }
                }
                int coordinateX = 50;
                int coordinateY = 50;
                Graph graph = new Graph();
                Node start = graph.addNode("start", coordinateX, coordinateY, "empty");
                NodeWithInt previousNode = regexNodeWithInt.getRegexNode().createGraph(graph, new NodeWithInt(start, coordinateX + 50), coordinateY, false);
                Node end = graph.addNode("end", previousNode.getCoordinateX(), coordinateY, "empty");
                graph.addEdge(previousNode.getNode(), end);
                return graph.toJSON();
            }
            return null;
        } catch (Exception e) {
            EmailSender.sendEmail(value,"getGraph", "RegexInput", e.getMessage());
            return null;
        }
    }

    @GetMapping("/alternative/{value}")
    public String getAlternativeForm(@PathVariable String value) {
        try {
            RegexNodeWithString regexNodeWithInt = createTree(value);
            if (regexNodeWithInt == null) {
                return null;
            }
            if (regexNodeWithInt.getRegexNode() != null) {
                boolean wasChanged = true;
                while (wasChanged) {
                    wasChanged = regexNodeWithInt.getRegexNode().convert();
                }
                if (regexNodeWithInt.getAnnotation().equals("normal")) {
                    return regexNodeWithInt.getRegexNode().modifiedToString();
                } else if (regexNodeWithInt.getAnnotation().equals("modified")) {
                    return regexNodeWithInt.getRegexNode().normalToString();
                }
                return null;
            }
            return null;
        } catch (Exception e) {
            EmailSender.sendEmail(value,"getAlternativeForm", "RegexInput", e.getMessage());
            return null;
        }
    }

    @GetMapping("/minimal/{value}")
    public String getMinimalForm(@PathVariable String value) {
        try {
            RegexNodeWithString regexNodeWithInt = createTree(value);
            if (regexNodeWithInt == null) {
                return null;
            }
            RegexNode clonedRegexNode = regexNodeWithInt.getRegexNode().clone();
            if (clonedRegexNode != null) {
                boolean wasChanged = true;
                while (wasChanged) {
                    wasChanged = clonedRegexNode.minimize();
                    if (wasChanged) {
                        clonedRegexNode.convert();
                    } else {
                        wasChanged = clonedRegexNode.convert();
                    }
                }
                if (regexNodeWithInt.getAnnotation().equals("normal") && !regexNodeWithInt.getRegexNode().normalToString().equals(clonedRegexNode.normalToString())) {
                    return clonedRegexNode.normalToString();
                } else if (regexNodeWithInt.getAnnotation().equals("modified") && !regexNodeWithInt.getRegexNode().modifiedToString().equals(clonedRegexNode.modifiedToString())) {
                    return clonedRegexNode.modifiedToString();
                }
                return null;
            }
            return null;
        } catch (Exception e) {
            EmailSender.sendEmail(value,"getMinimalForm", "RegexInput", e.getMessage());
            return null;
        }
    }

    @GetMapping("/functions/{value}")
    public String getFunctions(@PathVariable String value){
        try {
            RegexNodeWithString regexNodeWithInt = createTree(value);
            if (regexNodeWithInt == null) {
                return null;
            }
            if (regexNodeWithInt.getRegexNode() != null) {
                TransitionTable transitionTable = new TransitionTable(regexNodeWithInt.getRegexNode());
                return transitionTable.functionsToJSON();
            }
            return null;
        } catch (Exception e) {
            EmailSender.sendEmail(value,"getFunctions", "RegexInput", e.getMessage());
            return null;
        }
    }

    @GetMapping("/table/{value}")
    public String getTable(@PathVariable String value){
        try {
            RegexNodeWithString regexNodeWithInt = createTree(value);
            if (regexNodeWithInt == null) {
                return null;
            }
            if (regexNodeWithInt.getRegexNode() != null) {
                TransitionTable transitionTable = new TransitionTable(regexNodeWithInt.getRegexNode());
                return transitionTable.tableToJSON();
            }
            return null;
        } catch (Exception e) {
            EmailSender.sendEmail(value,"getTable", "RegexInput", e.getMessage());
            return null;
        }
    }

    @GetMapping("/c-code/{value}")
    public ResponseEntity<FileSystemResource> getCCode(@PathVariable String value){
        try {
            RegexNodeWithString regexNodeWithInt = createTree(value);
            if (regexNodeWithInt == null) {
                return null;
            }
            if (regexNodeWithInt.getRegexNode() != null) {
                TransitionTable transitionTable = new TransitionTable(regexNodeWithInt.getRegexNode());
                String fileName = System.getProperty("user.dir") + "/code/c/generated_code.c";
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
        } catch (Exception e) {
            EmailSender.sendEmail(value,"getCCode", "RegexInput", e.getMessage());
            return null;
        }
    }

    @GetMapping("/py-code/{value}")
    public ResponseEntity<FileSystemResource> getPythonCode(@PathVariable String value){
        try {
            RegexNodeWithString regexNodeWithInt = createTree(value);
            if (regexNodeWithInt == null) {
                return null;
            }
            if (regexNodeWithInt.getRegexNode() != null) {
                TransitionTable transitionTable = new TransitionTable(regexNodeWithInt.getRegexNode());
                String fileName = System.getProperty("user.dir") + "/code/python/generated_code.py";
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
        } catch (Exception e) {
            EmailSender.sendEmail(value,"getPythonCode", "RegexInput", e.getMessage());
            return null;
        }
    }

    @GetMapping("/java-package/{value}")
    public ResponseEntity<FileSystemResource> getJavaPackage(@PathVariable String value) {
        try {
            RegexNodeWithString regexNodeWithInt = createTree(value);
            if (regexNodeWithInt == null) {
                return null;
            }
            if (regexNodeWithInt.getRegexNode() != null) {

                TransitionTable transitionTable = new TransitionTable(regexNodeWithInt.getRegexNode());
                String directory = System.getProperty("user.dir") + "/code/java/";
                transitionTable.tableToJavaFile(directory);

                // Zip the generated files
                String zipFileName = System.getProperty("user.dir") + "/code/generated_package.zip";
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
        } catch (Exception e) {
            EmailSender.sendEmail(value,"getJavaPackage", "RegexInput", e.getMessage());
            return null;
        }
    }
}
