<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="model.Pedido"%>
<%@page import="state.EstadoPedido"%>
<%
    List<Pedido> listaPedidos = (List<Pedido>) request.getAttribute("listaPedidos");
    List<Pedido> listaPedidosDisponibles = (List<Pedido>) request.getAttribute("listaPedidosDisponibles");
    List<EstadoPedido> listaEstados = (List<EstadoPedido>) request.getAttribute("listaEstados");
%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <link rel="stylesheet" href="css/header.css?v=20260710">
    <link rel="stylesheet" href="css/admin.css?v=20260710">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css">
    <title>Mis entregas | YaGo!</title>
</head>
<body>

    <jsp:include page="componentes/header.jsp">
        <jsp:param name="paginaActiva" value="repartidor"/>
    </jsp:include>

    <div class="contenedor-admin">

        <h1 class="titulo-admin">Pedidos disponibles</h1>

        <div class="tabla-scroll">
        <table class="tabla-admin">

            <tr>
                <th>#</th>
                <th>Cliente</th>
                <th>Dirección</th>
                <th>Total</th>
                <th>Estado</th>
                <th>Acción</th>
            </tr>

            <% if (listaPedidosDisponibles == null || listaPedidosDisponibles.isEmpty()) { %>
                <tr><td colspan="6">No hay pedidos disponibles por el momento.</td></tr>
            <% } else {
                for (Pedido p : listaPedidosDisponibles) { %>

            <tr>
                <td><%= p.getIdPedido() %></td>
                <td><%= p.getNombreCliente() %></td>
                <td><%= p.getDireccionEntrega() %></td>
                <td>S/ <%= String.format("%.2f", p.getTotal()) %></td>
                <td><%= p.getNombreEstado() %></td>
                <td>
                    <form action="RepartidorServlet" method="post">
                        <input type="hidden" name="accion" value="tomarPedido">
                        <input type="hidden" name="idPedido" value="<%= p.getIdPedido() %>">
                        <button type="submit" class="btn-accion btn-desbloquear">Tomar pedido</button>
                    </form>
                </td>
            </tr>

            <% } } %>

        </table>
        </div>

        <h1 class="titulo-admin" style="margin-top:35px;">Mis entregas asignadas</h1>

        <div class="tabla-scroll">
        <table class="tabla-admin">

            <tr>
                <th>#</th>
                <th>Cliente</th>
                <th>Dirección</th>
                <th>Total</th>
                <th>Estado actual</th>
                <th>Actualizar estado</th>
            </tr>

            <% if (listaPedidos == null || listaPedidos.isEmpty()) { %>
                <tr><td colspan="6">Aún no tienes pedidos asignados.</td></tr>
            <% } else {
                for (Pedido p : listaPedidos) { %>

            <tr>
                <td><%= p.getIdPedido() %></td>
                <td><%= p.getNombreCliente() %></td>
                <td><%= p.getDireccionEntrega() %></td>
                <td>S/ <%= String.format("%.2f", p.getTotal()) %></td>
                <td><%= p.getNombreEstado() %></td>
                <td>
                    <form action="RepartidorServlet" method="post" style="display:flex;gap:5px;">
                        <input type="hidden" name="accion" value="cambiarEstado">
                        <input type="hidden" name="idPedido" value="<%= p.getIdPedido() %>">

                        <select name="idEstadoPedido" class="select-inline">
                            <% if (listaEstados != null) {
                                for (EstadoPedido e : listaEstados) { %>
                                <option value="<%= e.getId() %>" <%= e.getId() == p.getIdEstadoPedido() ? "selected" : "" %>>
                                    <%= e.getNombre() %>
                                </option>
                            <% } } %>
                        </select>

                        <button type="submit" class="btn-accion btn-desbloquear">Actualizar</button>
                    </form>
                </td>
            </tr>

            <% } } %>

        </table>
        </div>

    </div>

</body>
</html>
