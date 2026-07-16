<%-- 
    Document   : inicio
    Created on : 27 jun. 2026, 10:50:09 p. m.
    Author     : ARIANNA01
--%>

<%@page import="model.Usuario"%>
<%@page import="java.util.List"%>
<%@page import="model.Producto"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    Usuario usuario = (Usuario) session.getAttribute("usuario");
    List<Producto> listaProductos = (List<Producto>) request.getAttribute("listaProductos");
    String busqueda = (String) request.getAttribute("busqueda");

    if (usuario == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    if (busqueda == null) {
        busqueda = "";
    }
%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link rel="stylesheet" href="css/inicio.css?v=20260710">
        <link rel="stylesheet" href="css/header.css?v=20260710">
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css">
        <title>Inicio | YaGo!</title>
    </head>
    <body>
        
        <jsp:include page="componentes/header.jsp">
        <jsp:param name="paginaActiva" value="inicio"/>
        </jsp:include>
        
        <section class="banner">

            <h1>

            Hola, <%= usuario.getNombres() %> 👋

            </h1>

            <p>

            ¿Qué te gustaría comer hoy?

            </p>

            <form action="ProductoServlet" method="get" class="form-buscar">

                <input
                id="inputBuscar"
                type="text"
                name="q"
                value="<%= busqueda %>"
                placeholder="Buscar platos o restaurantes...">

                <button type="submit">
                    <i class="fa-solid fa-magnifying-glass"></i>
                </button>

            </form>

        </section>
            
        <section class="categorias">

        <button class="btn-categoria activo" data-filtro="todos">🍽️ Todos</button>

        <button class="btn-categoria" data-filtro="hamburguesa">🍔 Hamburguesas</button>

        <button class="btn-categoria" data-filtro="pizza">🍕 Pizzas</button>

        <button class="btn-categoria" data-filtro="pollo">🍗 Pollos</button>

        <button class="btn-categoria" data-filtro="sushi">🍣 Sushi</button>

        <button class="btn-categoria" data-filtro="bebida">🥤 Bebidas</button>

        <button class="btn-categoria" data-filtro="postre">🍰 Postres</button>

        </section>
            <section class="productos">

                <h2>Productos destacados</h2>

                <div class="contenedor-productos" id="contenedorProductos">

                    <%
if (listaProductos != null && !listaProductos.isEmpty()) {

    for (Producto producto : listaProductos) {

        String textoBusqueda = (producto.getNombre() + " " + producto.getDescripcion() + " "
                + producto.getNombreRestaurante()).toLowerCase();
%>

<div class="card-producto"
     data-texto="<%= textoBusqueda %>">

    <img src="img/productos/<%= producto.getImagen() %>"
         alt="<%= producto.getNombre() %>">

    <h3><%= producto.getNombre() %></h3>

    <p class="restaurante">
    <%= producto.getNombreRestaurante() %>
    </p>

    <p class="detalle">
    ⭐ <%= producto.getCalificacion() %>
    &nbsp;&nbsp;
    🕒 <%= producto.getTiempoEntregaPromedio() %> min
 </p>
    
    <p class="precio">
        S/ <%= String.format("%.2f", producto.getPrecio()) %>
    </p>

    <form action="CarritoServlet" method="post">

        <input type="hidden"
               name="idProducto"
               value="<%= producto.getIdProducto() %>">

        <button type="submit">

            Agregar

        </button>

    </form>

</div>

<%
    }

} else {
%>

    <p class="sin-resultados">No se encontraron productos.</p>

<%
}
%>
                </div>

                <p class="sin-resultados oculto" id="mensajeSinResultados">
                    No hay productos que coincidan con ese filtro.
                </p>

            </section>
            <script src="js/inicio.js"></script>
    </body>
</html>
