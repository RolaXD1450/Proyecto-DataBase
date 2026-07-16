<%-- 
    Document   : header
    Created on : 28 jun. 2026, 8:15:44 p. m.
    Author     : ARIANNA01
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="model.Usuario"%>
<%
    String paginaActiva = request.getParameter("paginaActiva");

    if (paginaActiva == null) {
        paginaActiva = "";
    }

    Usuario usuarioHeader = (Usuario) session.getAttribute("usuario");
    int idTipoHeader = (usuarioHeader != null && usuarioHeader.getTipoUsuario() != null)
            ? usuarioHeader.getTipoUsuario().getIdTipoUsuario() : 1;
%>

<header>

    <div class="logo">

        <a href="${pageContext.request.contextPath}/ProductoServlet">

            <img src="${pageContext.request.contextPath}/img/logo.png" alt="YaGo">

            <span>YaGo!</span>

        </a>

    </div>

    <nav>

<% if (idTipoHeader == 3) { %>

        <a href="${pageContext.request.contextPath}/AdminDashboardServlet"
           class="<%= paginaActiva.equals("admin") ? "activo" : "" %>">

            <i class="fa-solid fa-chart-line"></i>
            Panel admin

        </a>

<% } else if (idTipoHeader == 2) { %>

        <a href="${pageContext.request.contextPath}/RepartidorServlet"
           class="<%= paginaActiva.equals("repartidor") ? "activo" : "" %>">

            <i class="fa-solid fa-motorcycle"></i>
            Mis entregas

        </a>

<% } else { %>

        <a href="${pageContext.request.contextPath}/ProductoServlet"
           class="<%= paginaActiva.equals("inicio") ? "activo" : "" %>">

            <i class="fa-solid fa-house"></i>
            Inicio

        </a>

        <a href="${pageContext.request.contextPath}/pedidos.jsp"
           class="<%= paginaActiva.equals("pedidos") ? "activo" : "" %>">

            <i class="fa-solid fa-box"></i>
            Pedidos

        </a>

        <a href="${pageContext.request.contextPath}/carrito.jsp"
           class="<%= paginaActiva.equals("carrito") ? "activo" : "" %>">

            <i class="fa-solid fa-cart-shopping"></i>
            Carrito

        </a>

<% } %>

        <div class="menu-cuenta">

            <button class="btn-cuenta" id="btnCuenta">

                <i class="fa-solid fa-user"></i>

                <%= usuarioHeader != null ? usuarioHeader.getNombres() : "Mi cuenta" %>

                <i class="fa-solid fa-chevron-down"></i>

            </button>

            <div class="dropdown" id="menuCuenta">

                <a href="#">
                    <i class="fa-solid fa-user-pen"></i>
                    Mi perfil
                </a>

<% if (idTipoHeader == 3) { %>
                <a href="${pageContext.request.contextPath}/AdminUsuariosServlet">
                    <i class="fa-solid fa-users-gear"></i>
                    Usuarios y repartidores
                </a>

                <a href="${pageContext.request.contextPath}/AdminProductosServlet">
                    <i class="fa-solid fa-burger"></i>
                    Productos
                </a>

                <a href="${pageContext.request.contextPath}/AdminPedidosServlet">
                    <i class="fa-solid fa-truck"></i>
                    Pedidos
                </a>
<% } %>

                <a href="${pageContext.request.contextPath}/LogoutServlet">
                    <i class="fa-solid fa-right-from-bracket"></i>
                    Cerrar sesión
                </a>

            </div>

        </div>

    </nav>

</header>

<script src="${pageContext.request.contextPath}/js/header.js"></script>
