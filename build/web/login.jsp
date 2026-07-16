<%-- 
    Document   : login
    Created on : 27 jun. 2026, 6:28:45 p. m.
    Author     : ARIANNA01
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html lang="es">
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>YaGo! | Iniciar sesión</title>
        
        <link rel="stylesheet" href="css/estilos.css">
    </head>
    <body>
        <div class="contenedor-login">

    <div class="card-login">

        <div class="lado-izquierdo">

            <div class="logo">
                <img src="img/logo.png" alt="Logo YaGo">
            </div>

            <h1>Bienvenido a YaGo!</h1>

            <p class="subtitulo">
                Tu comida favorita, más cerca de ti.
            </p>

        </div>

        <div class="lado-derecho">

            <% if (request.getAttribute("mensaje") != null) { %>
                <p class="mensaje-error"><%= request.getAttribute("mensaje") %></p>
            <% } %>

            <% if (request.getAttribute("mensajeExito") != null) { %>
                <p class="mensaje-exito"><%= request.getAttribute("mensajeExito") %></p>
            <% } %>

            <form action="LoginServlet" method="post">

                <label>Correo electrónico</label>

                <input
                    type="email"
                    name="correo"
                    placeholder="Ingresa tu correo"
                    required>

                <label>Contraseña</label>

                <input
                    type="password"
                    name="password"
                    autocomplete="current-password"
                    placeholder="Ingresa tu contraseña"
                    required>

                <button type="submit">

                    Iniciar sesión

                </button>

            </form>

            <p class="registro">

                ¿No tienes una cuenta?

                <a href="registro.jsp">

                    Regístrate gratis

                </a>

            </p>

        </div>

    </div>

</div>
    </body>
</html>
