import React from 'react';
import {URL} from "./App";

class FileDownloadButton extends React.Component {
    downloadCFile = async () => {
        try {
            const response = await fetch(URL + '/api/input/c-code');
            const blob = await response.blob();

            // Create a Blob URL for the downloaded file
            const url = window.URL.createObjectURL(blob);

            // Create a link element and trigger a click to download the file
            const a = document.createElement('a');
            a.href = url;
            a.download = 'generated_code.c';
            document.body.appendChild(a);
            a.click();
            document.body.removeChild(a);

            // Release the Blob URL after the download
            window.URL.revokeObjectURL(url);
        } catch (error) {
            console.error('Error downloading .c file:', error);
        }
    };

    downloadPythonFile = async () => {
        try {
            const response = await fetch(URL + '/api/input/py-code');
            const blob = await response.blob();

            // Create a Blob URL for the downloaded file
            const url = window.URL.createObjectURL(blob);

            // Create a link element and trigger a click to download the file
            const a = document.createElement('a');
            a.href = url;
            a.download = 'generated_code.py';
            document.body.appendChild(a);
            a.click();
            document.body.removeChild(a);

            // Release the Blob URL after the download
            window.URL.revokeObjectURL(url);
        } catch (error) {
            console.error('Error downloading .py file:', error);
        }
    };

    downloadJavaPackage = async () => {
        try {
            const response = await fetch(URL + '/api/input/java-package');
            const blob = await response.blob();

            // Create a Blob URL for the downloaded file
            const url = window.URL.createObjectURL(blob);

            // Create a link element and trigger a click to download the file
            const a = document.createElement('a');
            a.href = url;
            a.download = 'generated_package.zip';
            document.body.appendChild(a);
            a.click();
            document.body.removeChild(a);

            // Release the Blob URL after the download
            window.URL.revokeObjectURL(url);
        } catch (error) {
            console.error('Error downloading .zip file:', error);
        }
    };

    render() {
        return (
            <div>
                <button onClick={this.downloadCFile}>Download .c File</button>
                <button onClick={this.downloadPythonFile}>Download .py File</button>
                <button onClick={this.downloadJavaPackage}>Download .java Files</button>
            </div>
        );
    }
}

export default FileDownloadButton;