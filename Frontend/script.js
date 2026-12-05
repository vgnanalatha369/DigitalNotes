
const API_URL = "http://localhost:8388/api/notes";

async function getNotes() {

    try {
        const response = await fetch(API_URL);

        if (!response.ok) {
            throw new Error("Failed to fetch notes");
        }

        const notes = await response.json();

        const table = document.getElementById("notesTable");

        table.innerHTML = "";

        if (notes.length === 0) {
            table.innerHTML = `
                <tr>
                    <td colspan="8">No notes found</td>
                </tr>
            `;
            return;
        }

        notes.forEach(note => {

            const row = document.createElement("tr");

            const values = [
                note.noteId,
                note.title,
                note.content,
                note.category,
                note.priority,
                note.isPinned,
                note.createdDate,
                note.lastUpdatedDate
            ];

            values.forEach(value => {
                const cell = document.createElement("td");
                cell.textContent = value ?? "";
                row.appendChild(cell);
            });

            table.appendChild(row);
        });

    } catch (error) {

        document.getElementById("message").textContent =
            "Error connecting to backend: " + error.message;
    }
}

getNotes();