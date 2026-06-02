const API = "http://localhost:8080/servicios";

const tablaServicios = document.getElementById("tablaServicios");

const formServicio = document.getElementById("formServicio");

let editando = false;
let servicioId = null;

// ===============================
// LISTAR SERVICIOS
// ===============================

async function listarServicios() {

    const response = await fetch(API);

    const servicios = await response.json();

    tablaServicios.innerHTML = "";

    servicios.forEach(servicio => {

        tablaServicios.innerHTML += `

        <tr>

            <td>${servicio.servicioId}</td>
            <td>${servicio.nombreServicio}</td>
            <td>${servicio.descripcion}</td>
            <td>${servicio.precio}</td>
            <td>${servicio.duracionMinutos} min</td>
            <td>${servicio.estado}</td>

            <td>

                <button class="btn btn-warning btn-sm"
                    onclick="editarServicio(${servicio.servicioId})">

                    Editar

                </button>

                <button class="btn btn-danger btn-sm"
                    onclick="eliminarServicio(${servicio.servicioId})">

                    Eliminar

                </button>

            </td>

        </tr>

        `;

    });

}

// ===============================
// GUARDAR SERVICIO
// ===============================

formServicio.addEventListener("submit", async (e) => {

    e.preventDefault();

    try {

        const servicio = {

            nombreServicio:
            document.getElementById("nombreServicio").value,

            descripcion:
            document.getElementById("descripcion").value,

            precio:
            document.getElementById("precio").value,

            duracionMinutos:
            document.getElementById("duracionMinutos").value,

            estado:
                document.getElementById("estado").value === "true"

        };

        let response;

        if(editando){

            response = await fetch(`${API}/${servicioId}`, {

                method: "PUT",

                headers: {
                    "Content-Type": "application/json"
                },

                body: JSON.stringify(servicio)

            });

            alert("Servicio actualizado");

            editando = false;
            servicioId = null;

        } else {

            response = await fetch(API, {

                method: "POST",

                headers: {
                    "Content-Type": "application/json"
                },

                body: JSON.stringify(servicio)

            });

            alert("Servicio guardado");

        }

        formServicio.reset();

        listarServicios();

    } catch(error){

        console.error(error);

    }

});

// ===============================
// ELIMINAR SERVICIO
// ===============================

async function eliminarServicio(id){

    await fetch(`${API}/${id}`, {

        method: "DELETE"

    });

    listarServicios();

}

// ===============================
// EDITAR SERVICIO
// ===============================

async function editarServicio(id){

    const response = await fetch(`${API}/${id}`);

    const servicio = await response.json();

    document.getElementById("nombreServicio").value =
        servicio.nombreServicio;

    document.getElementById("descripcion").value =
        servicio.descripcion;

    document.getElementById("precio").value =
        servicio.precio;

    document.getElementById("duracionMinutos").value =
        servicio.duracionMinutos;

    document.getElementById("estado").value =
        servicio.estado;

    editando = true;

    servicioId = id;

}

// ===============================
// INICIO
// ===============================

listarServicios();