const btnCuenta = document.getElementById("btnCuenta");
const menuCuenta = document.getElementById("menuCuenta");

if (btnCuenta && menuCuenta) {

    btnCuenta.addEventListener("click", function (e) {

        e.stopPropagation();

        menuCuenta.classList.toggle("mostrar");

    });

    document.addEventListener("click", function () {

        menuCuenta.classList.remove("mostrar");

    });

    menuCuenta.addEventListener("click", function (e) {

        e.stopPropagation();

    });

}

