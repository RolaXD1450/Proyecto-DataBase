<%-- 
    Document   : carrito
    Created on : 28 jun. 2026, 11:49:34 a. m.
    Author     : ARIANNA01
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="model.ItemCarrito"%>
<%@page import="util.CalculadoraPedido"%>
<%
    List<ItemCarrito> carrito = (List<ItemCarrito>) session.getAttribute("carrito");
%>
<!DOCTYPE html>
<html lang="es">
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link rel="stylesheet" href="css/carrito.css?v=20260710">
        <link rel="stylesheet" href="css/header.css?v=20260710">
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css">
        <title>Mi carrito | YaGo</title>
    </head>
    <body>

    <jsp:include page="componentes/header.jsp">
    <jsp:param name="paginaActiva" value="carrito"/>
    </jsp:include>

        <div class="contenedor">

    

    <%
        if (carrito == null || carrito.isEmpty()) {
    %>

        <div class="carrito-vacio">

            <i class="fa-solid fa-cart-shopping"></i>

            <h2>Tu carrito está vacío</h2>

            <p>Explora nuestros productos y agrega tus favoritos al carrito.</p>

            <a href="${pageContext.request.contextPath}/ProductoServlet"
               class="btn-volver">

               Explorar productos
              </a>
                

        </div>

    <%
        } else {

            double total = 0;
    %>

    <div class="contenido-carrito">

        <div class="lista-productos">

        <%
            for (ItemCarrito item : carrito) {

                total += item.getSubtotal();
        %>

            <div class="card-carrito">

                <div class="imagen-producto">

                    <img src="img/productos/<%= item.getImagen() %>">
                </div>

                <div class="info">

                    <h2><%= item.getNombre() %></h2>

                    <p class="restaurante"><%= item.getNombreRestaurante() %></p>

                    <p class="detalle">

                        ⭐ <%= item.getCalificacion() %>

                        🕒 <%= item.getTiempoEntregaPromedio() %> min

                    </p>

                    <h3>S/ <%= String.format("%.2f", item.getPrecio()) %></h3>

                    <div class="acciones">

                        <!-- Disminuir -->
                        <form action="ActualizarCarritoServlet" method="post">

                            <input type="hidden" name="idProducto" value="<%= item.getIdProducto() %>">

                            <input type="hidden" name="accion" value="disminuir">

                            <button type="submit">-</button>

                        </form>

                        <span><%= item.getCantidad() %></span>

                        <!-- Aumentar -->
                        <form action="ActualizarCarritoServlet" method="post">

                            <input type="hidden" name="idProducto" value="<%= item.getIdProducto() %>">

                            <input type="hidden" name="accion" value="aumentar">

                            <button type="submit">+</button>

                        </form>

                        <!-- Eliminar -->
                        <form action="ActualizarCarritoServlet" method="post">

                            <input type="hidden" name="idProducto" value="<%= item.getIdProducto() %>">

                            <input type="hidden" name="accion" value="eliminar">

                            <button type="submit" class="btn-eliminar">🗑</button>

                        </form>

                    </div>

                </div>

            </div>

        <%
            }

            double costoEnvio = CalculadoraPedido.costoEnvio();
            double tarifaServicio = CalculadoraPedido.costoServicio();
            double totalPagar = CalculadoraPedido.calcularTotal(total);
        %>

        </div>

        <div class="resumen">

            <h2>Resumen del pedido</h2>

            <br>

            <p>Subtotal: S/ <%= String.format("%.2f", total) %></p>

            <p>Costo de envío: S/ <%= String.format("%.2f", costoEnvio) %></p>

            <p>Tarifa de servicio: S/ <%= String.format("%.2f", tarifaServicio) %></p>

            <hr>

            <h3>Total a pagar: S/ <%= String.format("%.2f", totalPagar) %></h3>

            <br>

            <a href="${pageContext.request.contextPath}/DireccionServlet"
               class="btn-pagar">

               Continuar compra →

            </a>

        </div>

    </div>

    <%
        }
    %>

</div>

</body>
</html>
