<%-- 
    Document   : pago
    Created on : 28 jun. 2026, 8:09:14 p. m.
    Author     : ARIANNA01
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="model.ItemCarrito"%>
<%@page import="model.DireccionUsuario"%>
<%@page import="util.CalculadoraPedido"%>
<%
    List<ItemCarrito> carrito =
    (List<ItemCarrito>) session.getAttribute("carrito");

    List<DireccionUsuario> listaDirecciones =
    (List<DireccionUsuario>) request.getAttribute("listaDirecciones");
    
    if (carrito == null || carrito.isEmpty()) {
        response.sendRedirect("carrito.jsp");
        return;
    }
%>

<!DOCTYPE html>
<html>
    <head>
        <link rel="stylesheet" href="css/header.css?v=20260710">
        <link rel="stylesheet" href="css/pago.css?v=20260710">
        <link rel="stylesheet"
          href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css">

        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Pago | YaGo!</title>
    </head>

<body>

    <jsp:include page="componentes/header.jsp">
        <jsp:param name="paginaActiva" value="carrito"/>
    </jsp:include>

    <div class="volver">

    <a href="${pageContext.request.contextPath}/carrito.jsp">

        <i class="fa-solid fa-arrow-left"></i>

        Volver al carrito

    </a>

</div>
    
    <div class="contenedor">

        <div class="contenido-pago">

            <!-- Columna izquierda -->
            
            <div class="datos">

    <form id="formPago"
          action="ConfirmarPedidoServlet"
          method="post">

        <!-- ===========================
             DIRECCIÓN
        ============================ -->

        <div class="card">

            <h2>
                <i class="fa-solid fa-location-dot"></i>
                Dirección de entrega
            </h2>

<%
if(listaDirecciones == null || listaDirecciones.isEmpty()){
%>

            <p>No tienes direcciones registradas.</p>

            <br>

            <a href="${pageContext.request.contextPath}/direccion.jsp"
               class="btn-direccion">

                <i class="fa-solid fa-plus"></i>

                Agregar dirección

            </a>

<%
}else{

    for(int i = 0; i < listaDirecciones.size(); i++){

    DireccionUsuario direccion = listaDirecciones.get(i);
%>

            <label class="direccion-item">

                <input type="radio"
                name="idDireccionUsuario"
                value="<%= direccion.getIdDireccionUsuario() %>"
                <%= i == 0 ? "checked" : "" %>
                required>

                <strong><%= direccion.getTipoDireccion() %></strong>

                <br>

                <%= direccion.getDireccion() %>

                <br>

                <small>

                    Referencia:
                    <%= direccion.getReferencia() %>

                </small>

            </label>

            <br>

<%
    }
%>

            <a href="${pageContext.request.contextPath}/direccion.jsp"
               class="btn-direccion">

                <i class="fa-solid fa-plus"></i>

                Agregar otra dirección

            </a>

<%
}
%>

        </div>

        <!-- ===========================
             MÉTODO DE PAGO
        ============================ -->

        <div class="card">

            <h2>

                <i class="fa-solid fa-credit-card"></i>

                Método de pago

            </h2>

            <label>

                <input type="radio"
                       name="metodoPago"
                       value="1"
                       checked>

                Tarjeta

            </label>

            <label>

                <input type="radio"
                       name="metodoPago"
                       value="2">

                Yape

            </label>

            <label>

                <input type="radio"
                       name="metodoPago"
                       value="3">

                Plin

            </label>

            <label>

                <input type="radio"
                       name="metodoPago"
                       value="4">

                Efectivo

            </label>

            <!-- Tarjeta -->

            <div id="datosTarjeta" class="datos-pago">

                <h3>Pago con tarjeta</h3>

                <input type="text"
                       name="nombreTarjeta"
                       placeholder="Nombre">

                <input type="text"
                       name="apellidoTarjeta"
                       placeholder="Apellidos">

                <input type="email"
                       name="correoTarjeta"
                       placeholder="Correo electrónico">

                <input type="text"
                       name="numeroTarjeta"
                       placeholder="Número de tarjeta">

                <div class="fila">

                    <input type="text"
                           name="fechaVencimiento"
                           placeholder="MM/AA">

                    <input type="password"
                           name="cvv"
                           placeholder="CVV">

                </div>

            </div>

            <!-- Yape -->

            <div id="datosYape" class="datos-pago oculto">

                <h3>Pago con Yape</h3>

                <input type="text"
                       name="nombreYape"
                       placeholder="Nombre">

                <input type="text"
                       name="apellidoYape"
                       placeholder="Apellidos">

                <input type="email"
                       name="correoYape"
                       placeholder="Correo electrónico">

                <input type="text"
                       name="celularYape"
                       placeholder="Número de celular">

            </div>

            <!-- Plin -->

            <div id="datosPlin" class="datos-pago oculto">

                <h3>Pago con Plin</h3>

                <input type="text"
                       name="nombrePlin"
                       placeholder="Nombre">

                <input type="text"
                       name="apellidoPlin"
                       placeholder="Apellidos">

                <input type="email"
                       name="correoPlin"
                       placeholder="Correo electrónico">

                <input type="text"
                       name="celularPlin"
                       placeholder="Número de celular">

            </div>

            <!-- Efectivo -->

            <div id="datosEfectivo" class="datos-pago oculto">

                <h3>Pago en efectivo</h3>

                <label>¿Con cuánto pagarás?</label>

                <input type="number"
                       name="montoEfectivo"
                       placeholder="S/ 50.00">

                <p class="nota">

                    El repartidor llevará el vuelto correspondiente.

                </p>

            </div>

        </div>

    </form>

</div>
            

            <!-- Columna derecha -->
            <div class="resumen">

                <h2>Resumen del pedido</h2>

                <%
                    double subtotal = 0;

                    for (ItemCarrito item : carrito) {
                        subtotal += item.getSubtotal();
                    }

                    double envio = CalculadoraPedido.costoEnvio();
                    double servicio = CalculadoraPedido.costoServicio();
                    double total = CalculadoraPedido.calcularTotal(subtotal);
                %>

                <p>Subtotal: S/ <%= String.format("%.2f", subtotal) %></p>

                <p>Envío: S/ <%= String.format("%.2f", envio) %></p>

                <p>Servicio: S/ <%= String.format("%.2f", servicio) %></p>

                <hr>

                <h3>Total: S/ <%= String.format("%.2f", total) %></h3>

                <br>

                <button type="submit"
                        form="formPago"
                        class="btn-confirmar">

                    Confirmar pedido

                </button>

            </div>

        </div>

    </div>
                <script src="js/pago.js"></script>
                
</body>
</html>
