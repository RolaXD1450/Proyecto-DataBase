<%-- 
    Document   : pedidos
    Created on : 28 jun. 2026, 4:23:12 p. m.
    Author     : ARIANNA01
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="model.Pedido"%>
<%@page import="model.DetallePedido"%>
<%@page import="model.Usuario"%>
<%@page import="dao.PedidoDAO"%>
<%@page import="daoimpl.PedidoDAOImpl"%>
<%@page import="dao.DetallePedidoDAO"%>
<%@page import="daoimpl.DetallePedidoDAOImpl"%>
<%
    Usuario usuarioSesion = (Usuario) session.getAttribute("usuario");

    if (usuarioSesion == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    PedidoDAO pedidoDAO = new PedidoDAOImpl();
    DetallePedidoDAO detalleDAO = new DetallePedidoDAOImpl();

    List<Pedido> listaPedidos = pedidoDAO.listarPorUsuario(usuarioSesion.getIdUsuario());

    String confirmado = request.getParameter("confirmado");
%>
<!DOCTYPE html>
<html lang="es">
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link rel="stylesheet" href="css/pedidos.css?v=20260710">
        <link rel="stylesheet" href="css/header.css?v=20260710">
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css">
        <title>Mis pedidos | YaGo!</title>
    </head>
    <body>

        <jsp:include page="componentes/header.jsp">
        <jsp:param name="paginaActiva" value="pedidos"/>
        </jsp:include>

        <div class="contenedor">

<% if (confirmado != null) { %>

    <div class="banner-exito">
        <i class="fa-solid fa-circle-check"></i>
        ¡Tu pedido #<%= confirmado %> se registró correctamente!
    </div>

<% }

    if (listaPedidos == null || listaPedidos.isEmpty()) { %>

    <div class="sin-pedidos">

        <i class="fa-solid fa-box-open"></i>

        <h2>Aún no tienes pedidos</h2>

        <p>

            Cuando realices tu primera compra,

            podrás verla aquí.

        </p>

        <a href="ProductoServlet" class="btn-explorar">

            Explorar productos

        </a>

    </div>

<% } else { %>

    <h1 class="titulo-pedidos">Mis pedidos</h1>

    <div class="lista-pedidos">

    <% for (Pedido pedido : listaPedidos) {

        List<DetallePedido> detalles = detalleDAO.listarPorPedido(pedido.getIdPedido());
    %>

        <div class="card-pedido">

            <div class="cabecera-pedido">

                <div>
                    <strong>Pedido #<%= pedido.getIdPedido() %></strong>
                    <span class="fecha"><%= pedido.getFechaPedido() %></span>
                </div>

                <span class="badge-estado estado-<%= pedido.getIdEstadoPedido() %>">
                    <%= pedido.getNombreEstado() %>
                </span>

            </div>

            <div class="detalle-pedido">

                <% for (DetallePedido d : detalles) { %>

                    <div class="item-detalle">
                        <span><%= d.getCantidad() %>x <%= d.getNombreProducto() %></span>
                        <span>S/ <%= String.format("%.2f", d.getSubtotal()) %></span>
                    </div>

                <% } %>

            </div>

            <div class="pie-pedido">

                <span>Dirección: <%= pedido.getDireccionEntrega() %></span>

                <% if (pedido.getNombreRepartidor() != null) { %>
                    <span>Repartidor: <%= pedido.getNombreRepartidor() %></span>
                <% } %>

                <strong>Total: S/ <%= String.format("%.2f", pedido.getTotal()) %></strong>

            </div>

        </div>

    <% } %>

    </div>

<% } %>

</div>

    </body>
</html>
