<%-- 
    Document   : direccion
    Created on : 29 jun. 2026, 2:46:59 a. m.
    Author     : ARIANNA01
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link rel="stylesheet" href="css/header.css?v=20260710">

        <link rel="stylesheet" href="css/direccion.css?v=20260710">

        <link rel="stylesheet"
          href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css">

        
        <title>Agregar dirección | YaGo!</title>

   
</head>

<body>

    <jsp:include page="componentes/header.jsp">

    <jsp:param name="paginaActiva" value="carrito"/>

    </jsp:include>

    <div class="contenedor">

        <h1>
            
            <a href="pago.jsp" class="btn-volver">

             <i class="fa-solid fa-arrow-left"></i>

             Volver

            </a>

            <i class="fa-solid fa-location-dot"></i>

            Agregar dirección

        </h1>

        <div class="card-direccion">

        <form action="AgregarDireccionServlet" method="post">
            
            <div class="grupo">
            <label>Tipo de dirección</label>

            <select name="tipoDireccion" required>

                <option value="">Seleccione...</option>

                <option>Casa</option>

                <option>Departamento</option>

                <option>Oficina</option>

                <option>Hotel</option>

                <option>Otro</option>

            </select>
            
            </div>

            <div class="grupo">
            <label>Dirección</label>

            <input type="text"
                   name="direccion"
                   required>
            </div>

            <div class="grupo">
            <label>Referencia</label>

            <input type="text"
                   name="referencia">
            </div>

            <div class="grupo">
            <label>Instrucciones para el repartidor</label>

            <textarea name="instrucciones"
                      rows="4"></textarea>
            </div>

            <button type="submit" class="btn-guardar">

                Guardar dirección

            </button>

        </form>

    </div>

</body>

</html>
