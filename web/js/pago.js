const radios = document.querySelectorAll('input[name="metodoPago"]');

const tarjeta = document.getElementById("datosTarjeta");
const yape = document.getElementById("datosYape");
const plin = document.getElementById("datosPlin");
const efectivo = document.getElementById("datosEfectivo");

function mostrarFormulario(){

    tarjeta.classList.add("oculto");
    yape.classList.add("oculto");
    plin.classList.add("oculto");
    efectivo.classList.add("oculto");

    const valor = document.querySelector('input[name="metodoPago"]:checked').value;

    if(valor=="1") tarjeta.classList.remove("oculto");
    if(valor=="2") yape.classList.remove("oculto");
    if(valor=="3") plin.classList.remove("oculto");
    if(valor=="4") efectivo.classList.remove("oculto");

}

radios.forEach(radio=>{

    radio.addEventListener("change",mostrarFormulario);

});

mostrarFormulario();

