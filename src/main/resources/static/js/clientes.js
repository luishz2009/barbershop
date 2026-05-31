const API = "http://localhost:8080/clientes";

const tablaClientes = document.getElementById("tablaClientes");

const formCliente = document.getElementById("formCliente");

let editando = false;
let clienteId = null;

// ===============================
// LISTAR CLIENTES
// ===============================

async function listarClientes() {

    const response = await fetch(API);

    const clientes = await response.json();

    tablaClientes.innerHTML = "";

    clientes.forEach(cliente => {

        tablaClientes.innerHTML += `

        <tr>        
            <td>${cliente.clienteId}</td>
            <td>${cliente.nombres}</td>
            <td>${cliente.apellidos}</td>
            <td>${cliente.telefono}</td>
            <td>${cliente.correo}</td>
            <td>${cliente.fechaRegistro}</td>
            <td>${cliente.estado}</td>         
        <td>

            <button class="btn btn-warning btn-sm"
                onclick="editarCliente(${cliente.clienteId})">Editar
            </button>
            <button class="btn btn-danger btn-sm"
                    onclick="eliminarCliente(${cliente.clienteId})">Eliminar
            </button>
        </td>
               
        </tr>
        
        `;
    });

}

// ===============================
// GUARDAR CLIENTE
// ===============================

formCliente.addEventListener("submit", async (e) => {

    e.preventDefault();

    try {

        const cliente = {

            nombres: document.getElementById("nombres").value,
            apellidos: document.getElementById("apellidos").value,
            telefono: document.getElementById("telefono").value,
            correo: document.getElementById("correo").value,
            fechaRegistro: document.getElementById("fechaRegistro").value,
            estado: document.getElementById("estado").value === "true"

        };

        console.log(cliente);

let response;

if(editando){

    response = await fetch(`${API}/${clienteId}`, {

        method: "PUT",

            headers: {
            "Content-Type": "application/json"
        },

        body: JSON.stringify(cliente)

    });

    alert("Cliente actualizado");

    editando = false;

    clienteId = null;

}else{

    response = await fetch(API, {

        method: "POST",

        headers: {
            "Content-Type": "application/json"
        },

        body: JSON.stringify(cliente)

    });

    alert("Cliente guardado");

}
// =========================
// LIMPIAR FORMULARIO
// =========================
formCliente.reset();
// =========================
// RECARGAR TABLA
// =========================
listarClientes();

    } catch(error){

        console.error(error);

    }

});

// ===============================
// ELIMINAR CLIENTE
// ===============================

async function eliminarCliente(id) {

    await fetch(`${API}/${id}`, {

        method: "DELETE"

    });

    await listarClientes();
}
// ===============================
// EDITAR CLIENTE
// ===============================

async function editarCliente(id){

    const response = await fetch(`${API}/${id}`);

const cliente = await response.json();

document.getElementById("nombres").value = cliente.nombres;

document.getElementById("apellidos").value = cliente.apellidos;

document.getElementById("telefono").value = cliente.telefono;

document.getElementById("correo").value = cliente.correo;

document.getElementById("fechaRegistro").value = cliente.fechaRegistro;

document.getElementById("estado").value = cliente.estado;

editando = true;

clienteId = id;

}
// ===============================
// INICIO
// ===============================
listarClientes();



