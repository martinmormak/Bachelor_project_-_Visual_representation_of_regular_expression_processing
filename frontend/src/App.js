import React, { useState } from "react";
import GraphComponent from "./graph";
import Input from "./input";
import Drawing from "./drawing";

export default function App() {
  const [elements, setElements] = useState([]);
  const [drawingMode, setDrawingMode] = useState(false);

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
          <Input getFromJavaBackend={getFromJavaBackend} />
          <GraphComponent elements={elements} />
        </div>
      ) : (
        <div>
          <Drawing />
        </div>
      )}
    </div>
  );
}
