<%-- 
    Document   : registro
    Created on : 27 jun. 2026, 9:13:41 p. m.
    Author     : ARIANNA01
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link rel="stylesheet" href="css/estilos.css">
        <title>JSP Page</title>
    </head>
    <body>
        <div class="contenedor-login">
            <div class="card-login">
                <div class="lado-izquierdo">
                    <div class="logo">
                        <img src="img/logo.png" alt="Logo YaGo">
                        </div>

                        <h1>Únete a YaGo!</h1>
                        <p class="subtitulo">
                            Crea tu cuenta y disfruta de tus comidas favoritas.
                        </p>
                    </div>
                <div class="lado-derecho">

                    <% if (request.getAttribute("mensaje") != null) { %>
                        <p class="mensaje-error"><%= request.getAttribute("mensaje") %></p>
                    <% } %>

                    <form action="RegistroServlet" method="post">
                       <label>Nombres</label> 
                       
                       <input
                       type="text"
                       name="nombres"
                       placeholder="Ingresa tus nombres"
                       required>
                       
                       <label>Apellidos</label>
                       
                       <input
                        type="text"
                        name="apellidos"
                        placeholder="Ingresa tus apellidos"
                        required>

                <label>Correo electrónico</label>
                
                <input
                    type="email"
                    name="correo"
                    placeholder="Ingresa tu correo"
                    required>

                <label>Teléfono</label>
                
                <input
                    type="text"
                    name="telefono"
                    placeholder="Ingresa tu teléfono"
                    required>

                <label>Contraseña</label>
                                
                <input
                    id="password"
                    type="password"
                       name="password"
                       minlength="8"
                       maxlength="128"
                       autocomplete="new-password"
                    placeholder="Crea una contraseña"
                    required>

                <label>Confirmar contraseña</label>
                
                <input
                    id="confirmarPassword"
                    type="password"
                    name="confirmarPassword"
                    minlength="8"
                    maxlength="128"
                    autocomplete="new-password"
                    placeholder="Repite la contraseña"
                    required>

                <small id="avisoPassword" style="color:#B91C1C; display:none;">
                    Las contraseñas no coinciden.
                </small>

                <label>Tipo de usuario</label>
                
                <select name="idTipoUsuario" required>

                    <option value="">Seleccione...</option>

                    <option value="1">Cliente</option>

                    <option value="2">Repartidor</option>

                </select>
                
                <button type="submit">

                    Crear cuenta

                </button>
                
                    </form>
                    
                    <p class="registro">

                        ¿Ya tienes una cuenta?

                        <a href="login.jsp">

                            Inicia sesión

                        </a>

                    </p>
                </div>
                </div>
            </div>

    <script>
        const password = document.getElementById("password");
        const confirmar = document.getElementById("confirmarPassword");
        const aviso = document.getElementById("avisoPassword");
        const formulario = document.querySelector("form");

        function validarCoincidencia() {
            const coinciden = password.value === confirmar.value;
            aviso.style.display = coinciden || confirmar.value === "" ? "none" : "block";
            return coinciden;
        }

        if (confirmar) {
            confirmar.addEventListener("input", validarCoincidencia);
            password.addEventListener("input", validarCoincidencia);
        }

        if (formulario) {
            formulario.addEventListener("submit", function (e) {
                if (!validarCoincidencia()) {
                    e.preventDefault();
                }
            });
        }
    </script>

    </body>
</html>
