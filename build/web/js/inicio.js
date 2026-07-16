// Filtro de categorias (client-side) y busqueda en vivo.
// NOTA: el menu de "Mi cuenta" ya se maneja en header.js; aqui NO se
// vuelve a tocar #btnCuenta / #menuCuenta para evitar que ambos scripts
// se pisen entre si (ese era el bug por el que el menu no se abria).

const botonesCategoria = document.querySelectorAll(".btn-categoria");
const tarjetasProducto = document.querySelectorAll(".card-producto");
const inputBuscar = document.getElementById("inputBuscar");
const mensajeSinResultados = document.getElementById("mensajeSinResultados");

let filtroActivo = "todos";

function aplicarFiltros() {

    const texto = inputBuscar ? inputBuscar.value.trim().toLowerCase() : "";
    let visibles = 0;

    tarjetasProducto.forEach(function (tarjeta) {

        const contenido = tarjeta.getAttribute("data-texto") || "";

        const coincideCategoria = filtroActivo === "todos" || contenido.includes(filtroActivo);
        const coincideTexto = texto === "" || contenido.includes(texto);

        if (coincideCategoria && coincideTexto) {
            tarjeta.classList.remove("oculto");
            visibles++;
        } else {
            tarjeta.classList.add("oculto");
        }

    });

    if (mensajeSinResultados) {
        mensajeSinResultados.classList.toggle("oculto", visibles !== 0 || tarjetasProducto.length === 0);
    }

}

botonesCategoria.forEach(function (boton) {

    boton.addEventListener("click", function () {

        botonesCategoria.forEach(function (b) { b.classList.remove("activo"); });
        boton.classList.add("activo");

        filtroActivo = boton.getAttribute("data-filtro");

        aplicarFiltros();

    });

});

if (inputBuscar) {
    inputBuscar.addEventListener("input", aplicarFiltros);
}
