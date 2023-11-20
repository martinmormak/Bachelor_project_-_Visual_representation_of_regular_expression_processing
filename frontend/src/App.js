import React, { useState } from 'react';
import GraphComponent from './graph';
import Input from './input';

export default function App() {
  const [elements, setElements] = useState([]);

  const getFromJavaBackend = async () => {
    try {
      const response = await fetch(`http://localhost:8080/api/input/graph`, {
        method: 'GET',
        headers: {
          'Content-Type': 'application/json',
        },
      });

      if (response.ok) {
        const data = await response.text();
        setElements(JSON.parse(data));
      } else {
        throw new Error('Network response was not ok.');
      }
    } catch (error) {
      console.error('There was a problem with the fetch operation:', error);
    }
  };
  return (
    <div className="App">
      <h1>Hello CodeSandbox</h1>
      <Input getFromJavaBackend={getFromJavaBackend} />
      <GraphComponent elements={elements} />
    </div>
  );
}
