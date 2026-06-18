const API_CITAS = "http://localhost:8080/citas";
const API_CLIENTES = "http://localhost:8080/clientes";
const API_EMPLEADOS = "http://localhost:8080/empleados";
const API_SERVICIOS = "http://localhost:8080/servicios";
const API_DETALLE_CITA = "http://localhost:8080/detalleCita";
const tablaCitas = document.getElementById("tablaCitas");

const tablaServiciosCita = document.getElementById("tablaServiciosCita");

const formCita = document.getElementById("formCita");

let serviciosSeleccionados = [];
let editando = false;
let citaId = null;

async function cargarClientes() {

    const response = await fetch(API_CLIENTES);

    const clientes = await response.json();

    const select = document.getElementById("clienteId");

    select.innerHTML = "";

    clientes.filter(cliente => cliente.estado === true)
    .forEach(cliente => {

        select.innerHTML += `
            <option value="${cliente.clienteId}">
                ${cliente.nombres} ${cliente.apellidos}
            </option>
        `;

    });
}

async function cargarEmpleados() {

    const response = await fetch(API_EMPLEADOS);

    const empleados = await response.json();

    const select = document.getElementById("empleadoId");

    select.innerHTML = "";

    empleados
        .filter(empleado => empleado.estado === true)
        .forEach(empleado => {

        select.innerHTML += `
            <option value="${empleado.empleadoId}">
                ${empleado.nombres} ${empleado.apellidos}
            </option>
        `;

    });
}

async function cargarServicios() {

    const response = await fetch(API_SERVICIOS);

    const servicios = await response.json();

    const select = document.getElementById("servicioId");

    select.innerHTML = "";

    servicios.forEach(servicio => {

        select.innerHTML += `
            <option
                value="${servicio.servicioId}"
                data-precio="${servicio.precio}">

                ${servicio.nombreServicio}

            </option>
        `;

    });

    mostrarPrecioServicio();

}

function mostrarPrecioServicio() {

    const select = document.getElementById("servicioId");

    const opcion =
        select.options[select.selectedIndex];

    document.getElementById("precioServicio").value =
        opcion.dataset.precio;

}

document
    .getElementById("servicioId")
    .addEventListener("change", mostrarPrecioServicio);
document
    .getElementById("btnAgregarServicio")
    .addEventListener("click", agregarServicio);

function agregarServicio() {

    const select =
        document.getElementById("servicioId");

    const opcion =
        select.options[select.selectedIndex];

    const servicio = {

        servicioId: parseInt(opcion.value),

        nombreServicio: opcion.text,

        precio: parseFloat(opcion.dataset.precio)

    };

    serviciosSeleccionados.push(servicio);

    actualizarTablaServicios();

}

function actualizarTablaServicios() {

    tablaServiciosCita.innerHTML = "";

    serviciosSeleccionados.forEach((servicio, index) => {

        tablaServiciosCita.innerHTML += `

        <tr>

            <td>${servicio.nombreServicio}</td>

            <td>$${servicio.precio}</td>

            <td>

                <button
                    class="btn btn-danger btn-sm"
                    onclick="eliminarServicio(${index})">

                    Eliminar

                </button>

            </td>

        </tr>

        `;

    });

    calcularTotal();

}

function eliminarServicio(index) {

    serviciosSeleccionados.splice(index, 1);

    actualizarTablaServicios();

}

function calcularTotal() {

    let total = 0;

    serviciosSeleccionados.forEach(servicio => {

        total += servicio.precio;

    });

    document.getElementById("totalServicios")
        .textContent =
        "$" + total.toLocaleString("es-CO");

}

formCita.addEventListener("submit", async (e) => {

    e.preventDefault();

    try {

        if (serviciosSeleccionados.length === 0) {

            alert("Debe agregar al menos un servicio");

            return;

        }
        let fechaSeleccionada =
            document.getElementById("fechaCita").value;

        const hoy = new Date();

        let fechaActual =
            hoy.getFullYear() + "-" +
            String(hoy.getMonth() + 1).padStart(2, "0") + "-" +
            String(hoy.getDate()).padStart(2, "0");

        if(fechaSeleccionada < fechaActual){

            alert(
                "No es posible registrar citas en fechas anteriores a la actual"
            );

            return;

        }
        fechaSeleccionada =
            document.getElementById("fechaCita").value;

        const horaInicioSeleccionada =
            document.getElementById("horaInicio").value;

        const ahora = new Date();

         fechaActual =
            ahora.toISOString().split("T")[0];

        // Si la cita es para hoy
        if(fechaSeleccionada === fechaActual){

            const horaActual =
                ahora.toTimeString().substring(0,5);

            if(horaInicioSeleccionada < horaActual){

                alert(
                    "No puede programar una cita en una hora que ya pasó"
                );

                return;

            }

        }

        const cita = {

            cliente: {
                clienteId:
                    parseInt(document.getElementById("clienteId").value)
            },

            empleado: {
                empleadoId:
                    parseInt(document.getElementById("empleadoId").value)
            },


            fechaCita:
            document.getElementById("fechaCita").value,

            horaInicio:
            document.getElementById("horaInicio").value,

            horaFin:
            document.getElementById("horaFin").value,

            estadoCita:
            document.getElementById("estadoCita").value,

            observacion:
            document.getElementById("observacion").value,

            fechaRegistro:
            document.getElementById("fechaRegistro").value

        };

        let responseCita;

        // =========================
        // EDITAR
        // =========================

        if (editando) {

            responseCita = await fetch(`${API_CITAS}/${citaId}`, {

                method: "PUT",

                headers: {
                    "Content-Type": "application/json"
                },

                body: JSON.stringify(cita)

            });

            if (!responseCita.ok) {

                alert("Error al actualizar la cita");

                return;

            }

             // =========================
            // BORRAR DETALLES ANTIGUOS
            // =========================

            await fetch(
                `${API_DETALLE_CITA}/cita/${citaId}`,
                {
                    method: "DELETE"
                }
            );
            // =========================
            // CREAR NUEVOS DETALLES
            // =========================

            for (const servicio of serviciosSeleccionados) {

                const detalle = {

                    cita: {
                        citaId: citaId
                    },

                    servicio: {
                        servicioId: servicio.servicioId
                    },

                    precio: servicio.precio

                };

                await fetch(API_DETALLE_CITA, {

                    method: "POST",

                    headers: {
                        "Content-Type": "application/json"
                    },

                    body: JSON.stringify(detalle)

                });

            }
            editando = false;

            citaId = null;

            alert("Cita actualizada");

        }

        // =========================
        // CREAR
        // =========================

        else {

            const empleadoSeleccionado =
                parseInt(document.getElementById("empleadoId").value);

            const fechaSeleccionada =
                document.getElementById("fechaCita").value;

            const horaInicioNueva =
                document.getElementById("horaInicio").value;

            const horaFinNueva =
                document.getElementById("horaFin").value;

            const responseValidacion =
                await fetch(API_CITAS);

            const citas =
                await responseValidacion.json();

            const conflicto = citas.some(citaExistente => {

                return citaExistente.empleado.empleadoId ===
                    empleadoSeleccionado

                    &&

                    citaExistente.fechaCita ===
                    fechaSeleccionada

                    &&

                    horaInicioNueva < citaExistente.horaFin

                    &&

                    horaFinNueva > citaExistente.horaInicio;

            });

            if (conflicto) {

                alert(
                    "El empleado ya tiene una cita en ese horario"
                );

                return;

            }

            responseCita = await fetch(API_CITAS, {

                method: "POST",

                headers: {
                    "Content-Type": "application/json"
                },

                body: JSON.stringify(cita)

            });

            if (!responseCita.ok) {

                const mensaje =
                    await responseCita.text();

                alert(mensaje);

                return;

            }

            const citaGuardada =
                await responseCita.json();

            // =========================
            // GUARDAR DETALLE CITA
            // =========================

            for (const servicio of serviciosSeleccionados) {

                const detalle = {

                    cita: {
                        citaId: citaGuardada.citaId
                    },

                    servicio: {
                        servicioId: servicio.servicioId
                    },

                    precio: servicio.precio

                };

                await fetch(API_DETALLE_CITA, {

                    method: "POST",

                    headers: {
                        "Content-Type": "application/json"
                    },

                    body: JSON.stringify(detalle)

                });

            }

            alert("Cita guardada correctamente");

        }

        // =========================
        // LIMPIAR FORMULARIO
        // =========================

        formCita.reset();

        serviciosSeleccionados = [];

        actualizarTablaServicios();

        // =========================
        // RECARGAR TABLA
        // =========================

        await listarCitas();

    } catch (error) {

        console.error(error);

    }

});

async function listarCitas() {

    const response = await fetch(API_CITAS);

    const citas = await response.json();

    tablaCitas.innerHTML = "";

    citas.forEach(cita => {

        tablaCitas.innerHTML += `

        <tr>

            <td>${cita.citaId}</td>

            <td>
                ${cita.cliente?.nombres || ""}
                ${cita.cliente?.apellidos || ""}
            </td>

            <td>
                ${cita.empleado?.nombres || ""}
                ${cita.empleado?.apellidos || ""}
            </td>

            <td>${cita.fechaCita}</td>

            <td>${cita.horaInicio}</td>

            <td>${cita.horaFin}</td>

            <td>${cita.estadoCita}</td>

            <td>

                <button
                    class="btn btn-warning btn-sm"
                    onclick="editarCita(${cita.citaId})">
            
                    Editar
            
                </button>
            
                <button
                    class="btn btn-danger btn-sm"
                    onclick="eliminarCita(${cita.citaId})">
            
                    Eliminar
            
                </button>
            
            </td>

        </tr>

        `;

    });

}

async function editarCita(id) {

    const response =
        await fetch(`${API_CITAS}/${id}`);

    const cita =
        await response.json();

    document.getElementById("clienteId").value =
        cita.cliente.clienteId;

    document.getElementById("empleadoId").value =
        cita.empleado.empleadoId;

    document.getElementById("fechaCita").value =
        cita.fechaCita;

    document.getElementById("horaInicio").value =
        cita.horaInicio;

    document.getElementById("horaFin").value =
        cita.horaFin;

    document.getElementById("estadoCita").value =
        cita.estadoCita;

    document.getElementById("observacion").value =
        cita.observacion;

    if (cita.fechaRegistro) {

        document.getElementById("fechaRegistro").value =
            cita.fechaRegistro.substring(0, 16);

    }

    editando = true;

    citaId = id;
// =========================
// CARGAR SERVICIOS DE LA CITA
// =========================

    const responseDetalles =
        await fetch(API_DETALLE_CITA);

    const detalles =
        await responseDetalles.json();

    serviciosSeleccionados = [];

    detalles
        .filter(detalle =>
            detalle.cita.citaId === id)
        .forEach(detalle => {

            serviciosSeleccionados.push({

                servicioId:
                detalle.servicio.servicioId,

                nombreServicio:
                detalle.servicio.nombreServicio,

                precio:
                    parseFloat(detalle.precio)

            });

        });

    actualizarTablaServicios();

}

async function eliminarCita(id) {

    if (!confirm("¿Desea eliminar la cita?")) {

        return;

    }

    await fetch(`${API_CITAS}/${id}`, {

        method: "DELETE"

    });

    listarCitas();

}
//Validar que no se ingrese una fecha anterior a la del dia actual
document.addEventListener("DOMContentLoaded", () => {

    const hoy = new Date();

    const fechaActual =
        hoy.getFullYear() + "-" +
        String(hoy.getMonth() + 1).padStart(2, "0") + "-" +
        String(hoy.getDate()).padStart(2, "0");

    document.getElementById("fechaCita")
        .setAttribute("min", fechaActual);

    const ahora = new Date();

    const fechaHora =
        ahora.getFullYear() + "-" +
        String(ahora.getMonth() + 1).padStart(2, "0") + "-" +
        String(ahora.getDate()).padStart(2, "0") + "T" +
        String(ahora.getHours()).padStart(2, "0") + ":" +
        String(ahora.getMinutes()).padStart(2, "0");

    document.getElementById("fechaRegistro").value =
        fechaHora;

});

cargarClientes();
cargarEmpleados();
cargarServicios();
listarCitas();