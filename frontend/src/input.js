import React from "react";
import "./input.css";
import generateRandomRegex from "./generator";

const Input = ({
                   generatedRegex,
                   setGeneratedRegex,
                   alternativeRegexForm,
                   setAlternativeRegexForm,
                   minimalRegexForm,
                   setMinimalRegexForm,
                   validationResult,
                   setValidationResult,
                   setElements,
                   setFunctionsArray,
                   setFunctionsCount,
                   setTransitionTable,
                   sendToJavaBackend
               }) => {
    /*const [generatedRegex, setGeneratedRegex] = useState("");
    const [alternativeRegexForm, setAlternativeRegexForm] = useState("");
    const [minimalRegexForm, setMinimalRegexForm] = useState(null);
    const [validationResult, setValidationResult] = useState(null);*/

    const generateRegex = () => {
        const newGeneratedRegex = generateRandomRegex();
        setGeneratedRegex(newGeneratedRegex);
        sendToJavaBackend(newGeneratedRegex);
    };

    const handleInputChange = (event) => {
        setGeneratedRegex(event.target.value);
        if (event.target.value === null || event.target.value === "") {
            setValidationResult(null);
            setAlternativeRegexForm(null);
            setMinimalRegexForm(null);
        } else {
            sendToJavaBackend(event.target.value);
        }
    };

    const clearRegex = () => {
        setGeneratedRegex("");
        setValidationResult(null);
        setMinimalRegexForm(null);
        setAlternativeRegexForm(null);
        setElements([]);
        setFunctionsArray(null);
        setFunctionsCount(0);
        setTransitionTable(null);
    };

    /*const sendToJavaBackend = async (value) => {
      try {
        const response = await fetch(
          URL+`/api/input/validate/${encodeURIComponent(value)}`,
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
          URL+`/api/input/alternative`,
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
        const response = await fetch(URL+`/api/input/minimal`, {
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
    };*/

    const inputStyle = {
        borderColor:
            validationResult === true
                ? "green"
                : validationResult === false
                    ? "red"
                    : "white",
        outline: "none",
    };

    return (
        <div>
            <div className="regex-input-textbox">
                <h3 htmlFor="regex">Input regular expression</h3>
                <input
                    type="text"
                    title={"regexInput"}
                    placeholder={"regular(expression)?"}
                    value={generatedRegex}
                    onChange={handleInputChange}
                    style={inputStyle}
                ></input>
            </div>
            <div className="regex-input-buttons">
                <button onClick={generateRegex}>Generate Example Regex</button>
                <button onClick={clearRegex}>Clear Input</button>
            </div>
            <div className="regex-informative-text">
                {alternativeRegexForm !== null ? (
                    alternativeRegexForm !== "" ? (
                        <div className="alternative_regex_form">
                            <p>Alternative form</p>
                            <p>{alternativeRegexForm}</p>
                        </div>
                    ) : (
                        <div className="no-regex-entered">
                            <p>No regex entered</p>
                            <p>Pleas enter your regex</p>
                        </div>
                    )
                ) : (
                    <div className="no-regex-entered">
                        <p>No regex entered</p>
                        <p>Pleas enter your regex</p>
                    </div>
                )}
                {minimalRegexForm !== null &&
                    (minimalRegexForm !== "" ? (
                        <div className="minimal_regex_form">
                            <p>Minimal form</p>
                            <p>{minimalRegexForm}</p>
                        </div>
                    ) : (
                        generatedRegex !== "" && (
                            <div className="regex-in-minimal-form">
                                <p>Entered regex have minimal form</p>
                            </div>
                        )
                    ))}
            </div>
        </div>
    );
};

export default Input;
