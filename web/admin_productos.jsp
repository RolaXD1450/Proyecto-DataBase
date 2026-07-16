<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="model.Producto"%>
<%
    List<Producto> listaProductos = (List<Producto>) request.getAttribute("listaProductos");
    List<model.Categoria> listaCategorias = (List<model.Categoria>) request.getAttribute("listaCategorias");
    List<model.Restaurante> listaRestaurantes = (List<model.Restaurante>) request.getAttribute("listaRestaurantes");
%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <link rel="stylesheet" href="css/header.css?v=20260710">
    <link rel="stylesheet" href="css/admin.css?v=20260710">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css">
    <title>Productos | YaGo!</title>
</head>
<body>

    <jsp:include page="componentes/header.jsp">
        <jsp:param name="paginaActiva" value="admin"/>
    </jsp:include>

    <div class="contenedor-admin">

        <div class="tabs-admin">
            <a href="AdminDashboardServlet">Dashboard</a>
            <a href="AdminUsuariosServlet">Usuarios y repartidores</a>
            <a href="AdminProductosServlet" class="activo">Productos</a>
            <a href="AdminPedidosServlet">Pedidos</a>
        </div>

        <h1 class="titulo-admin">Productos</h1>

        <div class="panel-formulario">

            <h2>Agregar nuevo producto</h2>

            <form action="AdminProductosServlet" method="post" enctype="multipart/form-data">

                <div class="fila-formulario">
                    <input type="text" name="nombre" placeholder="Nombre del producto" required>
                    <input type="text" name="descripcion" placeholder="Descripción" required>
                    <input type="number" step="0.10" min="0" name="precio" placeholder="Precio (S/)" required>
                </div>

                <div class="fila-formulario">

                    <select name="idCategoria" required>
                        <option value="" disabled selected>Categoría</option>
                        <% if (listaCategorias != null) {
                            for (model.Categoria c : listaCategorias) { %>
                            <option value="<%= c.getIdCategoria() %>"><%= c.getNombre() %></option>
                        <% } } %>
                    </select>

                    <select name="idRestaurante" required>
                        <option value="" disabled selected>Restaurante</option>
                        <% if (listaRestaurantes != null) {
                            for (model.Restaurante r : listaRestaurantes) { %>
                            <option value="<%= r.getIdRestaurante() %>"><%= r.getNombre() %></option>
                        <% } } %>
                    </select>

                    <input type="file" name="imagen" accept="image/*">
                </div>

                <button type="submit" class="btn-guardar">Guardar producto</button>

            </form>

        </div>

        <div class="panel-formulario">

            <h2>Agregar nuevo restaurante</h2>

            <form action="AdminProductosServlet" method="post">

                <input type="hidden" name="accion" value="agregarRestaurante">

                <div class="fila-formulario">
                    <input type="text" name="nombreRestaurante" placeholder="Nombre del restaurante" required>
                    <input type="text" name="direccion" placeholder="Dirección" required>
                    <input type="text" name="telefono" placeholder="Teléfono" required>
                </div>

                <div class="fila-formulario">
                    <label style="color:#64748B;font-size:13px;">Hora apertura
                        <input type="time" name="horaApertura" required>
                    </label>
                    <label style="color:#64748B;font-size:13px;">Hora cierre
                        <input type="time" name="horaCierre" required>
                    </label>
                    <input type="number" step="0.1" min="0" max="5" name="calificacion" placeholder="Calificación (0-5)" value="5.0" required>
                    <input type="number" min="0" name="tiempoEntregaPromedio" placeholder="Tiempo de entrega (min)" value="30" required>
                </div>

                <div class="fila-formulario">
                    <input type="text" name="descripcion" placeholder="Descripción (opcional)" style="flex:1;">
                </div>

                <button type="submit" class="btn-guardar">Guardar restaurante</button>

            </form>

        </div>

        <div class="tabla-scroll">
        <table class="tabla-admin">

            <tr>
                <th>#</th>
                <th>Imagen</th>
                <th>Nombre</th>
                <th>Restaurante</th>
                <th>Precio</th>
                <th>Categoría</th>
                <th>Acción</th>
            </tr>

            <% if (listaProductos != null) {
                for (Producto p : listaProductos) { %>

            <tr>
                <td><%= p.getIdProducto() %></td>
                <td><img src="img/productos/<%= p.getImagen() %>" alt="" style="width:50px;height:50px;object-fit:cover;border-radius:8px;"></td>
                <td><%= p.getNombre() %></td>
                <td><%= p.getNombreRestaurante() %></td>
                <td>S/ <%= String.format("%.2f", p.getPrecio()) %></td>
                <td><%= p.getNombreCategoria() != null ? p.getNombreCategoria() : "—" %></td>
                <td>
                    <form action="AdminProductosServlet" method="post" style="display:inline;"
                          onsubmit="return confirm('¿Eliminar este producto?');">
                        <input type="hidden" name="accion" value="eliminar">
                        <input type="hidden" name="idProducto" value="<%= p.getIdProducto() %>">
                        <button type="submit" class="btn-accion btn-eliminar-admin">Eliminar</button>
                    </form>
                </td>
            </tr>

            <% } } %>

        </table>
        </div>

    </div>

</body>
</html>
