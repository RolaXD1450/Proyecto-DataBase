<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="model.ProductoVendido"%>
<%@page import="java.util.List"%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <link rel="stylesheet" href="css/header.css?v=20260710">
    <link rel="stylesheet" href="css/admin.css?v=20260710">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css">
    <title>Panel admin | YaGo!</title>
</head>
<body>

    <jsp:include page="componentes/header.jsp">
        <jsp:param name="paginaActiva" value="admin"/>
    </jsp:include>

    <div class="contenedor-admin">

        <div class="tabs-admin">
            <a href="AdminDashboardServlet" class="activo">Dashboard</a>
            <a href="AdminUsuariosServlet">Usuarios y repartidores</a>
            <a href="AdminProductosServlet">Productos</a>
            <a href="AdminPedidosServlet">Pedidos</a>
        </div>

        <h1 class="titulo-admin">Panel de administración</h1>

        <%= request.getAttribute("reporteHtml") %>

    </div>

</body>
</html>
