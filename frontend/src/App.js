import React, {useState} from "react";
import './App.css';
import Input from "./input";
import GraphComponent from "./graph";
import FunctionsComponent from "./functions";
import TableComponent from "./table";
import CodeComponent from "./code";
import Drawing from "./drawing";

export const URL = 'http://localhost:8080';

export default function App() {
    const [drawingMode, setDrawingMode] = useState(false);

    const [generatedRegex, setGeneratedRegex] = useState("");
    const [alternativeRegexForm, setAlternativeRegexForm] = useState("");
    const [minimalRegexForm, setMinimalRegexForm] = useState(null);
    const [elements, setElements] = useState([]);
    //const [transitionFunctions, setTransitionFunctions] = useState(null);
    const [functionsArray, setFunctionsArray] = useState(null);
    const [functionsCount, setFunctionsCount] = useState(0)
    const [transitionTable, setTransitionTable] = useState(null);
    const [validationResult, setValidationResult] = useState(null);

    const sendToJavaBackend = async (value) => {
        try {
            const response = await fetch(
                URL + `/api/input/validate/${encodeURIComponent(value)}`,
                {
                    method: "POST",
                    headers: {
                        "Content-Type": "application/json",
                    },
                    body: JSON.stringify({input: value}),
                }
            );

            if (response.ok) {
                //const data = await response.text();
                //console.log("Response from Java backend:", data);
                setValidationResult(true);
                await getAlternativeForm();
                await getMinimalForm();
                await getFromJavaBackend();
                await getTransitionFunctions();
                await getTransitionTable();
            } else {
                throw new Error("Network response was not ok.");
            }
        } catch (error) {
            console.error("There was a problem with the fetch operation:", error);
            setValidationResult(false);
        }
    };

    const getAlternativeForm = async () => {
        try {
            const response = await fetch(
                URL + `/api/input/alternative`,
                {
                    method: "GET",
                    headers: {
                        "Content-Type": "application/json",
                    },
                }
            );

            if (response.ok) {
                const alternativeRegexForm = await response.text();
                //console.log("Alternative form", alternativeRegexForm);
                setAlternativeRegexForm(alternativeRegexForm);
            } else {
                throw new Error("Network response was not ok.");
            }
        } catch (error) {
            console.error("There was a problem with the fetch operation:", error);
        }
    };

    const getMinimalForm = async () => {
        try {
            const response = await fetch(URL + `/api/input/minimal`, {
                method: "GET",
                headers: {
                    "Content-Type": "application/json",
                },
            });

            if (response.ok) {
                const minimalRegexForm = await response.text();
                //console.log("Minimal form", minimalRegexForm, ".");
                setMinimalRegexForm(minimalRegexForm);
            } else {
                throw new Error("Network response was not ok.");
            }
        } catch (error) {
            console.error("There was a problem with the fetch operation:", error);
        }
    };

    const getTransitionFunctions = async () => {
        try {
            const response = await fetch(URL + `/api/input/functions`, {
                method: "GET",
                headers: {
                    "Content-Type": "application/json",
                },
            });

            if (response.ok) {
                const transitionFunctions = await response.text();
                //console.log(JSON.parse(transitionFunctions));
                //setTransitionFunctions(JSON.parse(transitionFunctions));
                setFunctionsArray(JSON.parse(transitionFunctions).map(transition => {
                    if (transition.input === null) {
                        return `q<sub>${transition.nextState}</sub> = ${transition.value.replaceAll('.', '<span class="token">.</span>')}`;
                    } else if (transition.nextState === null) {
                        return `&delta;(q<sub>${transition.state}</sub>, ${transition.input}) = ${transition.value}`;
                    } else {
                        return `&delta;(q<sub>${transition.state}</sub>, ${transition.input}) = ${transition.value.replaceAll('.', '<span class="token">.</span>')} = q<sub>${transition.nextState}</sub>`;
                    }
                }));
                setFunctionsCount(0);
            } else {
                throw new Error("Network response was not ok.");
            }
        } catch (error) {
            console.error("There was a problem with the fetch operation:", error);
        }
    };

    const getTransitionTable = async () => {
        try {
            const response = await fetch(URL + `/api/input/table`, {
                method: "GET",
                headers: {
                    "Content-Type": "application/json",
                },
            });

            if (response.ok) {
                const transitionTable = await response.text();
                console.log(transitionTable);
                console.log(JSON.parse(transitionTable));
                //setTransitionTable(JSON.parse(transitionTable));

                const parsedData = JSON.parse(transitionTable);

                const groupedData = parsedData.reduce((acc, item) => {
                    const match = item.id.match(/^(q\d+)[A-Za-z0-9]/); // Extract the prefix excluding the last character
                    if (match) {
                        const prefix = match[1];
                        if (!acc[prefix]) {
                            acc[prefix] = [];
                        }

                        acc[prefix].push({
                            id: item.id,
                            value: item.value,
                        });
                    }

                    return acc;
                }, {});

                setTransitionTable(groupedData);

                console.log(groupedData);
            } else {
                throw new Error("Network response was not ok.");
            }
        } catch (error) {
            console.error("There was a problem with the fetch operation:", error);
        }
    };

    const getFromJavaBackend = async () => {
        try {
            const response = await fetch(URL + `/api/input/graph`, {
                method: "GET",
                headers: {
                    "Content-Type": "application/json",
                },
            });

            if (response.ok) {
                const data = await response.text();
                setElements(JSON.parse(data));
                //console.log(JSON.parse(data));
            } else {
                throw new Error("Network response was not ok.");
            }
        } catch (error) {
            console.error("There was a problem with the fetch operation:", error);
        }
    };

    return (
        <div className="App">
            <div className="navbar">
                {drawingMode !== true ? (
                    <ul className="taskbar">
                        <li onClick={() => setDrawingMode(false)} className="active">Start Page</li>
                        <li onClick={() => setDrawingMode(true)}>Drawing Page</li>
                    </ul>
                ) : (
                    <ul className="taskbar">
                        <li onClick={() => setDrawingMode(false)}>Start Page</li>
                        <li onClick={() => setDrawingMode(true)} className="active">Drawing Page</li>
                    </ul>
                )}
            </div>

            {drawingMode !== true ? (
                <div className="body">
                    <Input generatedRegex={generatedRegex}
                           setGeneratedRegex={setGeneratedRegex}
                           alternativeRegexForm={alternativeRegexForm}
                           setAlternativeRegexForm={setAlternativeRegexForm}
                           minimalRegexForm={minimalRegexForm}
                           setMinimalRegexForm={setMinimalRegexForm}
                           validationResult={validationResult}
                           setValidationResult={setValidationResult}
                           setElements={setElements}
                           setFunctionsArray={setFunctionsArray}
                           setFunctionsCount={setFunctionsCount}
                           setTransitionTable={setTransitionTable}
                           sendToJavaBackend={sendToJavaBackend}/>
                    <GraphComponent elements={elements}/>
                    <div className="transition-function-and-table">
                        <FunctionsComponent functionsArray={functionsArray}
                                            functionsCount={functionsCount}
                                            setFunctionsCount={setFunctionsCount}/>
                        <TableComponent transitionTable={transitionTable}
                                        functionsCount={functionsCount}/>
                    </div>
                    <CodeComponent/>
                </div>
            ) : (
                <div className="body">
                    <Drawing setDrawingMode={setDrawingMode}
                             setValidationResult={setValidationResult}
                             sendToJavaBackend={sendToJavaBackend}
                             getAlternativeForm={getAlternativeForm}
                             getMinimalForm={getMinimalForm}
                             getFromJavaBackend={getFromJavaBackend}
                             setGeneratedRegex={setGeneratedRegex}/>
                </div>
            )}
        </div>
    );
}
