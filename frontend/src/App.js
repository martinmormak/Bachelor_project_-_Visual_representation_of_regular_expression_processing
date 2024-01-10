import React, { useState } from "react";
import GraphComponent from "./graph";
import Input from "./input";
import Drawing from "./drawing";

export default function App() {
  const [drawingMode, setDrawingMode] = useState(false);

  const [generatedRegex, setGeneratedRegex] = useState("");
  const [alternativeRegexForm, setAlternativeRegexForm] = useState("");
  const [minimalRegexForm, setMinimalRegexForm] = useState(null);
  const [validationResult, setValidationResult] = useState(null);

  const sendToJavaBackend = async (value) => {
    try {
      const response = await fetch(
          `http://localhost:8080/api/input/validate/${encodeURIComponent(value)}`,
          {
            method: "POST",
            headers: {
              "Content-Type": "application/json",
            },
            body: JSON.stringify({ input: value }),
          }
      );

      if (response.ok) {
        const data = await response.text();
        console.log("Response from Java backend:", data);
        setValidationResult(true);
        getAlternativeForm();
        getMinimalForm();
        getFromJavaBackend();
      } else {
        throw new Error("Network response was not ok.");
      }
    } catch (error) {
      console.error("There was a problem with the fetch operation:", error);
      setValidationResult(false);
    }
  };

  const getAlternativeForm = async (value) => {
    try {
      const response = await fetch(
          `http://localhost:8080/api/input/alternative`,
          {
            method: "GET",
            headers: {
              "Content-Type": "application/json",
            },
          }
      );

      if (response.ok) {
        const alternativeRegexForm = await response.text();
        console.log("Alternative form", alternativeRegexForm);
        setAlternativeRegexForm(alternativeRegexForm);
      } else {
        throw new Error("Network response was not ok.");
      }
    } catch (error) {
      console.error("There was a problem with the fetch operation:", error);
    }
  };

  const getMinimalForm = async (value) => {
    try {
      const response = await fetch(`http://localhost:8080/api/input/minimal`, {
        method: "GET",
        headers: {
          "Content-Type": "application/json",
        },
      });

      if (response.ok) {
        const minimalRegexForm = await response.text();
        console.log("Minimal form", minimalRegexForm, ".");
        setMinimalRegexForm(minimalRegexForm);
      } else {
        throw new Error("Network response was not ok.");
      }
    } catch (error) {
      console.error("There was a problem with the fetch operation:", error);
    }
  };

  const [elements, setElements] = useState([]);

  const getFromJavaBackend = async () => {
    try {
      const response = await fetch(`http://localhost:8080/api/input/graph`, {
        method: "GET",
        headers: {
          "Content-Type": "application/json",
        },
      });

      if (response.ok) {
        const data = await response.text();
        setElements(JSON.parse(data));
        console.log(data);
      } else {
        throw new Error("Network response was not ok.");
      }
    } catch (error) {
      console.error("There was a problem with the fetch operation:", error);
    }
  };

  return (
    <div className="App">
      <div className="taskbar">
        <div className="taskbar">
          <button onClick={() => setDrawingMode(false)}>Start Page</button>
          <button onClick={() => setDrawingMode(true)}>Drawing Page</button>
        </div>
      </div>

      {drawingMode !== true ? (
        <div>
          <Input generatedRegex={generatedRegex}
                 setGeneratedRegex={setGeneratedRegex}
                 alternativeRegexForm={alternativeRegexForm}
                 setAlternativeRegexForm={setAlternativeRegexForm}
                 minimalRegexForm={minimalRegexForm}
                 setMinimalRegexForm={setMinimalRegexForm}
                 validationResult={validationResult}
                 setValidationResult={setValidationResult}
                 sendToJavaBackend={sendToJavaBackend}/>
          <GraphComponent elements={elements} />
        </div>
      ) : (
        <div>
          <Drawing setDrawingMode={setDrawingMode}
                   setValidationResult={validationResult}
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
