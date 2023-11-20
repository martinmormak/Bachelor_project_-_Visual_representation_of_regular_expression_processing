import React, { useState } from 'react';
import generateRandomRegex from './generator';

const Input = ({ getFromJavaBackend }) => {
    const [generatedRegex, setGeneratedRegex] = useState('');
    const [alternativeRegexForm, setAlternatoveRegexForm] = useState('');
    const [minimalRegexForm, setMinimalRegexForm] = useState(null);
    const [validationResult, setValidationResult] = useState(null);
  
    const generateRegex = () => {
        const newGeneratedRegex = generateRandomRegex();
        setGeneratedRegex(newGeneratedRegex);
        sendToJavaBackend(newGeneratedRegex);
    };
  
    const handleInputChange = (event) => {
        setGeneratedRegex(event.target.value);
        if(event.target.value===null || event.target.value===''){
            setValidationResult(null);
            setAlternatoveRegexForm(null);
        }else{
            sendToJavaBackend(event.target.value);
        }
    };
  
    const clearRegex = () => {
        setGeneratedRegex('');
        setValidationResult(null);
    };
    
    const sendToJavaBackend = async (value) => {
        try {
            const response = await fetch(`http://localhost:8080/api/input/validate/${encodeURIComponent(value)}`, {
                method: 'POST',
                headers: {
                  'Content-Type': 'application/json',
                },
                body: JSON.stringify({ input: value }), // Adjust the body if needed
              });
            
            if (response.ok) {
                const data = await response.text();
                console.log('Response from Java backend:', data);
                setValidationResult(true);
                getAlternativeForm();
                getMinimalForm();
                getFromJavaBackend();
            } else {
                throw new Error('Network response was not ok.');
            }
        } catch (error) {
            console.error('There was a problem with the fetch operation:', error);
            setValidationResult(false);
        }
    };

    const getAlternativeForm = async (value) => {
        try {
            const response = await fetch(`http://localhost:8080/api/input/alternative`, {
                method: 'GET',
                headers: {
                    'Content-Type': 'application/json',
                },
              });
            
            if (response.ok) {
                const alternativeRegexForm = await response.text();
                console.log('Alternative form', alternativeRegexForm);
                setAlternatoveRegexForm(alternativeRegexForm)
            } else {
                throw new Error('Network response was not ok.');
            }
        } catch (error) {
            console.error('There was a problem with the fetch operation:', error);
        }
    };

    const getMinimalForm = async (value) => {
        try {
            const response = await fetch(`http://localhost:8080/api/input/minimal`, {
                method: 'GET',
                headers: {
                    'Content-Type': 'application/json',
                },
              });
            
            if (response.ok) {
                const minimalRegexForm = await response.text();
                console.log('Minimal form', minimalRegexForm, ".");
                setMinimalRegexForm(minimalRegexForm)
            } else {
                throw new Error('Network response was not ok.');
            }
        } catch (error) {
            console.error('There was a problem with the fetch operation:', error);
        }
    };

    
    
    const inputStyle = {
        borderColor: validationResult === true ? 'green' : validationResult === false ? 'red' : 'white',
        outline: 'none',
    };
    
    return (
        <div>
            <div>
                <input
                    type="text"
                    value={generatedRegex}
                    onChange={handleInputChange}
                    style={inputStyle}
                ></input>
            </div>
            <div>
                <button onClick={generateRegex}>Generate Example Regex</button>
                <button onClick={clearRegex}>Clear Input</button>
            </div>
            {alternativeRegexForm !== null ? (
                alternativeRegexForm !== '' ? (
                    <div>
                        <p>Alternative form</p>
                        <p>{alternativeRegexForm}</p>
                    </div>
                ): (
                    <div>
                        <p>No regex entered</p>
                    </div>
                )
            ): (
                <div>
                    <p>No regex entered</p>
                </div>
            )}
            {minimalRegexForm !== null && (
                minimalRegexForm !== '' ? (
                    <div>
                        <p>Minimal form</p>
                        <p>{minimalRegexForm}</p>
                    </div>
                ): generatedRegex !=='' && (
                    <div>
                        <p>Entered regex have minimal form</p>
                    </div>
                )
            )}
        </div>
    );
};

export default Input;
