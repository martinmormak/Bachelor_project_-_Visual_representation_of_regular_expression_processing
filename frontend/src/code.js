import React from 'react';

class FileDownloadButton extends React.Component {
    downloadCFile = async () => {
        try {
            const response = await fetch('http://localhost:8080/api/input/code');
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
            console.error('Error downloading C file:', error);
        }
    };

    render() {
        return (
            <div>
                <button onClick={this.downloadCFile}>Download C File</button>
            </div>
        );
    }
}

export default FileDownloadButton;