<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="model.Pedido"%>
<%@page import="model.Usuario"%>
<%@page import="state.EstadoPedido"%>
<%@page import="memento.EstadoPedidoMemento"%>
<%
    List<Pedido> listaPedidos = (List<Pedido>) request.getAttribute("listaPedidos");
    List<Usuario> listaRepartidores = (List<Usuario>) request.getAttribute("listaRepartidores");
    List<EstadoPedido> listaEstados = (List<EstadoPedido>) request.getAttribute("listaEstados");
    List<EstadoPedidoMemento> historialPedido = (List<EstadoPedidoMemento>) request.getAttribute("historialPedido");
    String idPedidoHistorial = (String) request.getAttribute("idPedidoHistorial");
%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <link rel="stylesheet" href="css/header.css?v=20260710">
    <link rel="stylesheet" href="css/admin.css?v=20260710">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css">
    <title>Pedidos | YaGo!</title>
</head>
<body>

    <jsp:include page="componentes/header.jsp">
        <jsp:param name="paginaActiva" value="admin"/>
    </jsp:include>

    <div class="contenedor-admin">

        <div class="tabs-admin">
            <a href="AdminDashboardServlet">Dashboard</a>
            <a href="AdminUsuariosServlet">Usuarios y repartidores</a>
            <a href="AdminProductosServlet">Productos</a>
            <a href="AdminPedidosServlet" class="activo">Pedidos</a>
        </div>

        <h1 class="titulo-admin">Pedidos</h1>

        <% if (historialPedido != null) { %>

        <div class="historial-caja">
            <h2>Historial del pedido #<%= idPedidoHistorial %> (patrón Memento)</h2>
            <ul>
                <% for (EstadoPedidoMemento m : historialPedido) { %>
                    <li><%= m.getFecha() %> — <%= m.getNombreEstado() %></li>
                <% } %>
            </ul>
        </div>

        <% } %>

        <div class="tabla-scroll">
        <table class="tabla-admin">

            <tr>
                <th>#</th>
                <th>Cliente</th>
                <th>Dirección</th>
                <th>Total</th>
                <th>Estado</th>
                <th>Repartidor</th>
                <th>Acciones</th>
            </tr>

            <% if (listaPedidos != null) {
                for (Pedido p : listaPedidos) { %>

            <tr>
                <td><%= p.getIdPedido() %></td>
                <td><%= p.getNombreCliente() %></td>
                <td><%= p.getDireccionEntrega() %></td>
                <td>S/ <%= String.format("%.2f", p.getTotal()) %></td>
                <td><%= p.getNombreEstado() %></td>
                <td>
                    <form action="AdminPedidosServlet" method="post" style="display:flex;gap:5px;">
                        <input type="hidden" name="accion" value="asignarRepartidor">
                        <input type="hidden" name="idPedido" value="<%= p.getIdPedido() %>">

                        <select name="idUsuarioRepartidor" class="select-inline">
                            <option value="">-- elegir --</option>
                            <% if (listaRepartidores != null) {
                                for (Usuario r : listaRepartidores) { %>
                                <option value="<%= r.getIdUsuario() %>"
                                    <%= r.getIdUsuario() == (p.getIdUsuarioRepartidor() == null ? -1 : p.getIdUsuarioRepartidor()) ? "selected" : "" %>>
                                    <%= r.getNombreCompleto() %>
                                </option>
                            <% } } %>
                        </select>

                        <button type="submit" class="btn-accion btn-desbloquear">Asignar</button>
                    </form>
                </td>
                <td style="display:flex; flex-direction:column; gap:6px;">

                    <form action="AdminPedidosServlet" method="post" style="display:flex;gap:5px;">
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

                        <button type="submit" class="btn-accion btn-desbloquear">Cambiar</button>
                    </form>

                    <div style="display:flex; gap:6px;">

                        <form action="AdminPedidosServlet" method="post">
                            <input type="hidden" name="accion" value="deshacer">
                            <input type="hidden" name="idPedido" value="<%= p.getIdPedido() %>">
                            <button type="submit" class="btn-accion btn-eliminar-admin">Deshacer</button>
                        </form>

                        <a href="AdminPedidosServlet?historial=<%= p.getIdPedido() %>" class="btn-accion btn-bloquear" style="text-decoration:none;">
                            Historial
                        </a>

                    </div>

                </td>
            </tr>

            <% } } %>

        </table>
        </div>

    </div>

</body>
</html>
