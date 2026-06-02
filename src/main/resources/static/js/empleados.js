const API = "http://localhost:8080/empleados";

const tablaEmpleados = document.getElementById("tablaEmpleados");

const formEmpleado = document.getElementById("formEmpleado");

let editando = false;
let empleadoId = null;

// ===============================
// LISTAR EMPLEADOS
// ===============================

async function listarEmpleados() {

    const response = await fetch(API);

    const empleados = await response.json();

    tablaEmpleados.innerHTML = "";

    empleados.forEach(empleado => {

        tablaEmpleados.innerHTML += `

        <tr>
            <td>${empleado.empleadoId}</td>
            <td>${empleado.nombres}</td>
            <td>${empleado.apellidos}</td>
            <td>${empleado.telefono}</td>
            <td>${empleado.correo}</td>
            <td>${empleado.cargo}</td>
            <td>${empleado.porcentajeComision}</td>
            <td>${empleado.estado}</td>

            <td>

                <button class="btn btn-warning btn-sm"
                    onclick="editarEmpleado(${empleado.empleadoId})">
                    Editar
                </button>

                <button class="btn btn-danger btn-sm"
                    onclick="eliminarEmpleado(${empleado.empleadoId})">
                    Eliminar
                </button>

            </td>

        </tr>

        `;
    });

}

// ===============================
// GUARDAR EMPLEADO
// ===============================

formEmpleado.addEventListener("submit", async (e) => {

    e.preventDefault();

    try {

        const empleado = {

            nombres: document.getElementById("nombres").value,
            apellidos: document.getElementById("apellidos").value,
            telefono: document.getElementById("telefono").value,
            correo: document.getElementById("correo").value,
            cargo: document.getElementById("cargo").value,
            porcentajeComision: document.getElementById("porcentajeComision").value,
            estado: document.getElementById("estado").value === "true"

        };

        let response;

        if(editando){

            response = await fetch(`${API}/${empleadoId}`, {

                method: "PUT",

                headers: {
                    "Content-Type": "application/json"
                },

                body: JSON.stringify(empleado)

            });

            alert("Empleado actualizado");

            editando = false;
            empleadoId = null;

        } else {

            response = await fetch(API, {

                method: "POST",

                headers: {
                    "Content-Type": "application/json"
                },

                body: JSON.stringify(empleado)

            });

            alert("Empleado guardado");

        }

        formEmpleado.reset();

        listarEmpleados();

    } catch(error){

        console.error(error);

    }

});

// ===============================
// ELIMINAR EMPLEADO
// ===============================

async function eliminarEmpleado(id){

    await fetch(`${API}/${id}`, {

        method: "DELETE"

    });

    await listarEmpleados();

}

// ===============================
// EDITAR EMPLEADO
// ===============================

async function editarEmpleado(id){

    const response = await fetch(`${API}/${id}`);

    const empleado = await response.json();

    document.getElementById("nombres").value = empleado.nombres;

    document.getElementById("apellidos").value = empleado.apellidos;

    document.getElementById("telefono").value = empleado.telefono;

    document.getElementById("correo").value = empleado.correo;

    document.getElementById("cargo").value = empleado.cargo;

    document.getElementById("porcentajeComision").value =
        empleado.porcentajeComision;

    document.getElementById("estado").value =
        empleado.estado;

    editando = true;

    empleadoId = id;

}

// ===============================
// INICIO
// ===============================

listarEmpleados();