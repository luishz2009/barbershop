const API_VENTAS = "http://localhost:8080/ventas";
const API_DETALLE_VENTA = "http://localhost:8080/detalleVenta";
const API_CITAS = "http://localhost:8080/citas";
const API_DETALLE_CITA = "http://localhost:8080/detalleCita";

const tablaVentas = document.getElementById("tablaVentas");
const tablaDetalleVenta = document.getElementById("tablaDetalleVenta");

const formVenta = document.getElementById("formVenta");

let detallesSeleccionados = [];

let totalVenta = 0;

let editando = false;
let ventaId = null;
async function cargarCitas() {

    const responseCitas =
        await fetch(API_CITAS);

    const citas =
        await responseCitas.json();

    const responseVentas =
        await fetch(API_VENTAS);

    const ventas =
        await responseVentas.json();

    const select =
        document.getElementById("citaId");

    select.innerHTML = "";

    const citasDisponibles = citas.filter(cita => {

        return !ventas.some(venta =>

            venta.cita &&
            venta.cita.citaId === cita.citaId

        );

    });

    citasDisponibles.forEach(cita => {

        select.innerHTML += `

            <option value="${cita.citaId}">

                Cita #${cita.citaId}
                - ${cita.cliente.nombres}
                ${cita.cliente.apellidos}

            </option>

        `;

    });

    if(citasDisponibles.length > 0){

        cargarDatosCita();

    }

}
document
    .getElementById("citaId")
    .addEventListener("change", cargarDatosCita);
async function cargarDatosCita() {

    const citaId =
        document.getElementById("citaId").value;

    const response =
        await fetch(API_CITAS);

    const citas =
        await response.json();

    const cita =
        citas.find(c => c.citaId == citaId);

    if(!cita) return;

    document.getElementById("clienteNombre").value =
        `${cita.cliente.nombres} ${cita.cliente.apellidos}`;

    document.getElementById("empleadoNombre").value =
        `${cita.empleado.nombres} ${cita.empleado.apellidos}`;

    document.getElementById("fechaVenta").value =
        cita.fechaCita + "T" + cita.horaInicio;

    await cargarDetalleVenta(citaId);

}
async function cargarDetalleVenta(citaId){

    const response =
        await fetch(API_DETALLE_CITA);

    const detalles =
        await response.json();

    detallesSeleccionados =
        detalles.filter(detalle =>
            detalle.cita.citaId == citaId);

    construirTablaDetalle();

}
function construirTablaDetalle(){

    tablaDetalleVenta.innerHTML = "";

    totalVenta = 0;

    detallesSeleccionados.forEach(detalle => {

        const subtotal =
            parseFloat(detalle.precio);

        totalVenta += subtotal;

        tablaDetalleVenta.innerHTML += `

        <tr>

            <td>Servicio</td>

            <td>
                ${detalle.servicio.nombreServicio}
            </td>

            <td>1</td>

            <td>
                $${subtotal.toLocaleString("es-CO")}
            </td>

            <td>
                $${subtotal.toLocaleString("es-CO")}
            </td>

        </tr>

        `;

    });

    document.getElementById("totalVenta")
        .textContent =
        "$" + totalVenta.toLocaleString("es-CO");

    document.getElementById("valorPagado").value =
        totalVenta;

}
formVenta.addEventListener("submit", async (e) => {

    e.preventDefault();

    try {

        const citaId =
            parseInt(document.getElementById("citaId").value);

        const responseCitas =
            await fetch(API_CITAS);

        const citas =
            await responseCitas.json();

        const cita =
            citas.find(c => c.citaId == citaId);

        const venta = {

            cita: {
                citaId: citaId
            },

            cliente: {
                clienteId: cita.cliente.clienteId
            },

            empleado: {
                empleadoId: cita.empleado.empleadoId
            },

            fechaVenta:
            document.getElementById("fechaVenta").value,

            total: totalVenta,

            estado:
            document.getElementById("estado").value

        };

        let responseVenta;
        if(editando){

            responseVenta =
                await fetch(`${API_VENTAS}/${ventaId}`, {

                    method: "PUT",

                    headers:{
                        "Content-Type":"application/json"
                    },

                    body: JSON.stringify(venta)

                });

            alert("Venta actualizada");
            document.getElementById("citaId").disabled = false;
            editando = false;
            ventaId = null;

        }else{
            const responseVentas =
                await fetch(API_VENTAS);

            const ventas =
                await responseVentas.json();

            const existeVenta =
                ventas.some(v =>
                    v.cita.citaId == citaId);

            if(existeVenta){

                alert(
                    "Esta cita ya fue facturada"
                );

                return;

            }

            responseVenta =
                await fetch(API_VENTAS, {

                    method: "POST",

                    headers:{
                        "Content-Type":"application/json"
                    },

                    body: JSON.stringify(venta)

                });

        }

        const ventaGuardada =
            await responseVenta.json();
        if(!editando){

            for(const detalle of detallesSeleccionados){

                const detalleVenta = {

                    venta: {
                        ventaId:
                        ventaGuardada.ventaId
                    },

                    tipoItem: "Servicio",

                    descripcion:
                    detalle.servicio.nombreServicio,

                    cantidad: 1,

                    precioUnitario:
                    detalle.precio,

                    subtotal:
                    detalle.precio,

                    fechaPago:
                    document.getElementById("fechaVenta").value,

                    metodoPago:
                    document.getElementById("metodoPago").value,

                    valorPagado:
                    document.getElementById("valorPagado").value

                };

                await fetch(API_DETALLE_VENTA, {

                    method: "POST",

                    headers:{
                        "Content-Type":"application/json"
                    },

                    body: JSON.stringify(detalleVenta)

                });

            }

        }

        alert("Venta guardada correctamente");

        await cargarCitas();

        formVenta.reset();

        detallesSeleccionados = [];

        tablaDetalleVenta.innerHTML = "";

        document.getElementById("totalVenta")
            .textContent = "$0";

        await cargarCitas();

        listarVentas();

    } catch(error){

        console.error(error);

    }

});
async function listarVentas(){

    const response =
        await fetch(API_VENTAS);

    const ventas =
        await response.json();

    tablaVentas.innerHTML = "";

    ventas.forEach(venta => {

        tablaVentas.innerHTML += `

        <tr>

            <td>${venta.ventaId}</td>
            <td>${venta.cita?.citaId}</td>

            <td>
                ${venta.cliente.nombres}
                ${venta.cliente.apellidos}
            </td>

            <td>
                ${venta.empleado.nombres}
                ${venta.empleado.apellidos}
            </td>

            <td>${venta.fechaVenta}</td>

            <td>
                $${parseFloat(venta.total)
            .toLocaleString("es-CO")}
            </td>

            <td>${venta.estado}</td>

            <td>

                <button
                    class="btn btn-warning btn-sm"
                    onclick="editarVenta(${venta.ventaId})">

                    Editar

                </button>

                <button
                    class="btn btn-danger btn-sm"
                    onclick="eliminarVenta(${venta.ventaId})">

                    Eliminar

                </button>

            </td>

        </tr>

        `;

    });

}
async function editarVenta(id){

    const response =
        await fetch(`${API_VENTAS}/${id}`);

    const venta =
        await response.json();

    // Crear temporalmente la opción
    const select =
        document.getElementById("citaId");

    select.innerHTML = `
        <option value="${venta.cita.citaId}">
            Cita #${venta.cita.citaId}
        </option>
    `;

    select.value = venta.cita.citaId;

    document.getElementById("citaId").value =
        venta.cita.citaId;

    document.getElementById("fechaVenta").value =
        venta.fechaVenta.substring(0,16);

    document.getElementById("estado").value =
        venta.estado;

    // =====================
    // BLOQUEAR CAMPOS
    // =====================

    document.getElementById("citaId").disabled = true;

    document.getElementById("clienteNombre").readOnly = true;

    document.getElementById("empleadoNombre").readOnly = true;

    document.getElementById("fechaVenta").readOnly = true;

    editando = true;

    ventaId = id;

    cargarDatosCita();

}

async function eliminarVenta(id){

    await fetch(`${API_VENTAS}/${id}`, {

        method:"DELETE"

    });

    listarVentas();

}
cargarCitas();
listarVentas();
