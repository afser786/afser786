const apiUrl = "/api/incidents"; // Spring Boot backend

// ---------------- Load Incidents ----------------
async function loadIncidents() {
    const res = await fetch(apiUrl);
    if (!res.ok) {
        alert("Error loading incidents");
        return;
    }

    const incidents = await res.json();
    const tableBody = document.querySelector("#incidentTable tbody");
    tableBody.innerHTML = "";

    incidents.forEach(incident => {
        const row = document.createElement("tr");
        row.innerHTML = `
            <td>${incident.id}</td>
            <td>${incident.title}</td>
            <td>${incident.description}</td>
            <td>${incident.status}</td>
        `;
        tableBody.appendChild(row);
    });
}

// ---------------- Create Incident ----------------
document.getElementById("incidentForm")?.addEventListener("submit", async function (e) {
    e.preventDefault();

    const title = document.getElementById("title").value;
    const description = document.getElementById("description").value;

    const res = await fetch(apiUrl, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ title, description })
    });

    if (res.ok) {
        document.getElementById("title").value = "";
        document.getElementById("description").value = "";
        loadIncidents(); // Refresh table
    } else {
        alert("Error creating incident");
    }
});

// ---------------- Logout ----------------
function logout() {
    window.location.href = "index.html";
}

// ---------------- Auto Load on Page Load ----------------
if (document.getElementById("incidentTable")) {
    loadIncidents();
}
