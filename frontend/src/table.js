import React, { useEffect } from "react";

const TableComponent = ({ transitionTable }) => {
    useEffect(() => {
        // Function to create and update the transition table
        const createTransitionTable = (data) => {
            const tableContainer = document.getElementById('transition-table-container');

            // Check if table already exists, and if so, remove it
            const existingTable = document.querySelector('.transition-table-table');
            if (existingTable) {
                tableContainer.removeChild(existingTable);
            }

            if (data) {
                const table = document.createElement('table');
                table.className = 'transition-table-table';

                const tbody = document.createElement('tbody');

                // Create header row
                const headerRow = document.createElement('tr');
                headerRow.appendChild(document.createElement('td')); // Empty cell
                Object.keys(data.transitions[0].transitions).forEach(character => {
                    const cell = document.createElement('td');
                    cell.id = character + '-cell';
                    cell.textContent = character;
                    headerRow.appendChild(cell);
                });
                tbody.appendChild(headerRow);

                // Create rows for each state
                data.transitions.forEach(transition => {
                    const row = document.createElement('tr');
                    const emptyCell = document.createElement('td');
                    emptyCell.id = transition.state + 'empty-cell';
                    emptyCell.innerHTML = 'q<sub>' + transition.state.slice(1) + '</sub>';
                    row.appendChild(emptyCell);

                    Object.keys(transition.transitions).forEach(character => {
                        const cell = document.createElement('td');
                        cell.id = transition.transitions[character].id;
                        if (transition.transitions[character].nextState !== "⊥") {
                            cell.innerHTML = 'q<sub>' + transition.transitions[character].nextState.slice(1) + '</sub>';
                        } else {
                            cell.innerHTML = '&perp;';
                        }
                        row.appendChild(cell);
                    });

                    tbody.appendChild(row);
                });

                table.appendChild(tbody);
                tableContainer.appendChild(table);
            }
        }

        // Call the function with your JSON data
        createTransitionTable(transitionTable);

    }, [transitionTable]); // Run the effect whenever transitionTable changes

    return (
        <div className="transition-table" id="transition-table-container"></div>
    );
};

export default TableComponent;