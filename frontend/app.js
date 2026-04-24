const API = "http://localhost:8080/api/pets";

const stateIcons = {
    DISPONIBLE: "🟢",
    EN_EVALUACION: "🟡",
    EN_PERIODO_DE_PRUEBA: "🩷",
    ADOPTADO: "💜",
    RECHAZADO: "🔴"
};

const stateLabels = {
    DISPONIBLE: "Disponible",
    EN_EVALUACION: "En Evaluación",
    EN_PERIODO_DE_PRUEBA: "Período de Prueba",
    ADOPTADO: "Adoptado",
    RECHAZADO: "Rechazado"
};

async function registerPet() {
    const name = document.getElementById("petName").value.trim();
    const species = document.getElementById("petSpecies").value;
    const breed = document.getElementById("petBreed").value.trim();
    const age = parseInt(document.getElementById("petAge").value);
    const message = document.getElementById("formMessage");

    if (!name || !species || !breed || isNaN(age)) {
        message.style.color = "#D63031";
        message.textContent = "Por favor completa todos los campos.";
        return;
    }

    const res = await fetch(API, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ name, species, breed, age })
    });

    const pet = await res.json();
    message.style.color = "#00B894";
    message.textContent = `✅ ${pet.name} registrado correctamente con ID: ${pet.id}`;

    document.getElementById("petName").value = "";
    document.getElementById("petSpecies").value = "";
    document.getElementById("petBreed").value = "";
    document.getElementById("petAge").value = "";

    loadPets();
}

async function loadPets() {
    const res = await fetch(API);
    const pets = await res.json();
    const grid = document.getElementById("petsGrid");

    if (pets.length === 0) {
        grid.innerHTML = `
            <div class="empty-state">
                <span class="empty-icon">🐾</span>
                <p>No hay mascotas registradas aún</p>
            </div>`;
        return;
    }

    grid.innerHTML = pets.map(pet => `
        <div class="pet-card">
            <div class="pet-card-header">
                <div class="pet-name">${getSpeciesIcon(pet.species)} ${pet.name}</div>
                <span class="pet-id">${pet.id}</span>
            </div>
            <div class="state-badge state-${pet.currentState}">
                ${stateIcons[pet.currentState] || "●"} ${stateLabels[pet.currentState] || pet.currentState}
            </div>
            <div class="pet-info">
                <div class="pet-info-item">Especie: <span>${pet.species}</span></div>
                <div class="pet-info-item">Raza: <span>${pet.breed}</span></div>
                <div class="pet-info-item">Edad: <span>${pet.age} año(s)</span></div>
            </div>
            <div class="pet-actions">
                ${getActions(pet)}
            </div>
        </div>
    `).join("");
}

function getSpeciesIcon(species) {
    const icons = { Perro: "🐶", Gato: "🐱", Conejo: "🐰", Ave: "🦜" };
    return icons[species] || "🐾";
}

function getActions(pet) {
    const actions = {
        DISPONIBLE: `
            <button class="btn-action btn-start" onclick="doAction('${pet.id}', 'start-evaluation')">
                Iniciar Evaluación
            </button>`,
        EN_EVALUACION: `
            <button class="btn-action btn-approve" onclick="doAction('${pet.id}', 'approve-evaluation')">
                Aprobar
            </button>
            <button class="btn-action btn-reject" onclick="doAction('${pet.id}', 'reject-evaluation')">
                Rechazar
            </button>`,
        EN_PERIODO_DE_PRUEBA: `
            <button class="btn-action btn-confirm" onclick="doAction('${pet.id}', 'confirm-adoption')">
                Confirmar Adopción
            </button>
            <button class="btn-action btn-return" onclick="doAction('${pet.id}', 'return-pet')">
                Devolver
            </button>`,
        RECHAZADO: `
            <button class="btn-action btn-reintegrate" onclick="doAction('${pet.id}', 'reintegrate')">
                Reintegrar
            </button>`,
        ADOPTADO: `<span style="font-size:13px;color:#5C4EE5;font-weight:600;">✅ Proceso completado</span>`
    };
    return actions[pet.currentState] || "";
}

async function doAction(id, action) {
    await fetch(`${API}/${id}/${action}`, { method: "PUT" });
    loadPets();
}

async function clearAllPets() {
    if (confirm("¿Estás seguro de que deseas eliminar todas las mascotas?")) {
        await fetch(API, { method: "DELETE" });
        loadPets();
    }
}

loadPets();