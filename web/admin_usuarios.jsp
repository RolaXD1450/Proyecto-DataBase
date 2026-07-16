<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="model.Usuario"%>
<%
    List<Usuario> listaUsuarios = (List<Usuario>) request.getAttribute("listaUsuarios");
    String filtro = (String) request.getAttribute("filtro");
    if (filtro == null) filtro = "";
    String resultado = request.getParameter("resultado");
%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <link rel="stylesheet" href="css/header.css?v=20260710">
    <link rel="stylesheet" href="css/admin.css?v=20260710">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css">
    <title>Usuarios | YaGo!</title>
</head>
<body>

    <jsp:include page="componentes/header.jsp">
        <jsp:param name="paginaActiva" value="admin"/>
    </jsp:include>

    <div class="contenedor-admin">

        <div class="tabs-admin">
            <a href="AdminDashboardServlet">Dashboard</a>
            <a href="AdminUsuariosServlet" class="activo">Usuarios y repartidores</a>
            <a href="AdminProductosServlet">Productos</a>
            <a href="AdminPedidosServlet">Pedidos</a>
        </div>

        <h1 class="titulo-admin">Usuarios y repartidores</h1>

        <% if ("creado".equals(resultado)) { %>
            <div style="background:#DCFCE7;color:#15803D;border:1px solid #86EFAC;border-radius:12px;padding:14px 20px;margin-bottom:20px;font-weight:600;">
                <i class="fa-solid fa-circle-check"></i> Cuenta creada correctamente.
            </div>
        <% } else if ("correo_repetido".equals(resultado)) { %>
            <div style="background:#FEE2E2;color:#B91C1C;border:1px solid #FCA5A5;border-radius:12px;padding:14px 20px;margin-bottom:20px;font-weight:600;">
                <i class="fa-solid fa-circle-exclamation"></i> Ya existe una cuenta registrada con ese correo. Usa otro correo.
            </div>
        <% } else if ("error".equals(resultado)) { %>
            <div style="background:#FEE2E2;color:#B91C1C;border:1px solid #FCA5A5;border-radius:12px;padding:14px 20px;margin-bottom:20px;font-weight:600;">
                <i class="fa-solid fa-circle-exclamation"></i> No se pudo crear la cuenta. Revisa la consola del servidor para ver el error exacto.
            </div>
        <% } else if ("password_invalida".equals(resultado)) { %>
            <div style="background:#FEE2E2;color:#B91C1C;border:1px solid #FCA5A5;border-radius:12px;padding:14px 20px;margin-bottom:20px;font-weight:600;">
                La contraseña debe tener entre 8 y 128 caracteres.
            </div>
        <% } %>

        <div class="panel-formulario">
            <h2>Crear cuenta (repartidor o administrador)</h2>

            <form action="AdminUsuariosServlet" method="post">

                <input type="hidden" name="accion" value="crear">

                <div class="fila-formulario">
                    <input type="text" name="nombres" placeholder="Nombres" required>
                    <input type="text" name="apellidos" placeholder="Apellidos" required>
                    <input type="email" name="correo" placeholder="Correo electrónico" required>
                    <input type="text" name="telefono" placeholder="Teléfono">
                </div>

                <div class="fila-formulario">
                    <input type="password" name="password" placeholder="Contraseña" minlength="8" maxlength="128" autocomplete="new-password" required>

                    <select name="idTipoUsuario" required>
                        <option value="2">Repartidor</option>
                        <option value="3">Administrador</option>
                    </select>
                </div>

                <button type="submit" class="btn-guardar">Crear cuenta</button>

            </form>
        </div>

        <div class="filtros-admin">
            <a href="AdminUsuariosServlet" class="<%= filtro.isEmpty() ? "activo" : "" %>">Todos</a>
            <a href="AdminUsuariosServlet?tipo=1" class="<%= "1".equals(filtro) ? "activo" : "" %>">Clientes</a>
            <a href="AdminUsuariosServlet?tipo=2" class="<%= "2".equals(filtro) ? "activo" : "" %>">Repartidores</a>
            <a href="AdminUsuariosServlet?tipo=3" class="<%= "3".equals(filtro) ? "activo" : "" %>">Administradores</a>
        </div>

        <div class="tabla-scroll">
        <table class="tabla-admin">

            <tr>
                <th>#</th>
                <th>Nombre</th>
                <th>Correo</th>
                <th>Teléfono</th>
                <th>Tipo</th>
                <th>Estado</th>
                <th>Intentos fallidos</th>
                <th>Acción</th>
            </tr>

            <% if (listaUsuarios != null) {
                for (Usuario u : listaUsuarios) { %>

            <tr>
                <td><%= u.getIdUsuario() %></td>
                <td><%= u.getNombreCompleto() %></td>
                <td><%= u.getCorreo() %></td>
                <td><%= u.getTelefono() %></td>
                <td><%= u.getTipoUsuario().getNombre() %></td>
                <td>
                    <span class="badge <%= "BLOQUEADO".equals(u.getEstado()) ? "bloqueado" : "activo" %>">
                        <%= u.getEstado() %>
                    </span>
                </td>
                <td><%= u.getIntentosFallidos() %></td>
                <td>
                    <form action="AdminUsuariosServlet" method="post" style="display:inline;">
                        <input type="hidden" name="idUsuario" value="<%= u.getIdUsuario() %>">

                        <% if ("BLOQUEADO".equals(u.getEstado())) { %>
                            <input type="hidden" name="accion" value="desbloquear">
                            <button type="submit" class="btn-accion btn-desbloquear">Desbloquear</button>
                        <% } else { %>
                            <input type="hidden" name="accion" value="bloquear">
                            <button type="submit" class="btn-accion btn-bloquear">Bloquear</button>
                        <% } %>
                    </form>
                </td>
            </tr>

            <% } } %>

        </table>
        </div>

    </div>

</body>
</html>
