package controller;

import dao.CategoriaDAO;
import dao.ProductoDAO;
import dao.RestauranteDAO;
import daoimpl.CategoriaDAOImpl;
import daoimpl.ProductoDAOImpl;
import daoimpl.RestauranteDAOImpl;
import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;
import model.Producto;
import model.Restaurante;
import model.Usuario;

@WebServlet(name = "AdminProductosServlet", urlPatterns = {"/AdminProductosServlet"})
@MultipartConfig(
        maxFileSize = 5 * 1024 * 1024,
        maxRequestSize = 6 * 1024 * 1024
)
public class AdminProductosServlet extends HttpServlet {

    private static final Set<String> FORMATOS_PERMITIDOS = Set.of("jpg", "jpeg", "png");
    private boolean esAdmin(HttpServletRequest request) {

        HttpSession session = request.getSession();
        Usuario usuario = (Usuario) session.getAttribute("usuario");

        return usuario != null && usuario.getTipoUsuario().getIdTipoUsuario() == 3;

    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        if (!esAdmin(request)) {
            response.sendRedirect("login.jsp");
            return;
        }

        ProductoDAO productoDAO = new ProductoDAOImpl();
        CategoriaDAO categoriaDAO = new CategoriaDAOImpl();
        RestauranteDAO restauranteDAO = new RestauranteDAOImpl();

        List<Producto> lista = productoDAO.listarProductos();

        request.setAttribute("listaProductos", lista);
        request.setAttribute("listaCategorias", categoriaDAO.listarTodas());
        request.setAttribute("listaRestaurantes", restauranteDAO.listarTodos());

        request.getRequestDispatcher("admin_productos.jsp").forward(request, response);

    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        if (!esAdmin(request)) {
            response.sendRedirect("login.jsp");
            return;
        }

        String accion = request.getParameter("accion");
        ProductoDAO productoDAO = new ProductoDAOImpl();

        if ("eliminar".equals(accion)) {

            int idProducto = Integer.parseInt(request.getParameter("idProducto"));
            productoDAO.eliminar(idProducto);
            response.sendRedirect("AdminProductosServlet");
            return;

        }

        if ("agregarRestaurante".equals(accion)) {

            String nombreRestaurante = request.getParameter("nombreRestaurante");
            String descripcion = request.getParameter("descripcion");
            String direccion = request.getParameter("direccion");
            String telefono = request.getParameter("telefono");
            String horaApertura = request.getParameter("horaApertura");
            String horaCierre = request.getParameter("horaCierre");
            double calificacion = Double.parseDouble(request.getParameter("calificacion"));
            int tiempoEntrega = Integer.parseInt(request.getParameter("tiempoEntregaPromedio"));

            Restaurante restaurante = new Restaurante();
            restaurante.setNombre(nombreRestaurante);
            restaurante.setDescripcion(descripcion);
            restaurante.setDireccion(direccion);
            restaurante.setTelefono(telefono);
            restaurante.setHoraApertura(horaApertura);
            restaurante.setHoraCierre(horaCierre);
            restaurante.setCalificacion(calificacion);
            restaurante.setTiempoEntregaPromedio(tiempoEntrega);

            RestauranteDAO restauranteDAO = new RestauranteDAOImpl();
            restauranteDAO.registrar(restaurante);

            response.sendRedirect("AdminProductosServlet");
            return;

        }

        String nombre = request.getParameter("nombre");
        String descripcion = request.getParameter("descripcion");
        double precio = Double.parseDouble(request.getParameter("precio"));
        int idCategoria = Integer.parseInt(request.getParameter("idCategoria"));
        int idRestaurante = Integer.parseInt(request.getParameter("idRestaurante"));

        String nombreImagen = guardarImagen(request);

        Producto producto = new Producto();

        producto.setNombre(nombre);
        producto.setDescripcion(descripcion);
        producto.setPrecio(precio);
        producto.setIdCategoria(idCategoria);
        producto.setIdRestaurante(idRestaurante);

        if (nombreImagen != null) {
            producto.setImagen(nombreImagen);
        } else {
            producto.setImagen("default.png");
        }

        productoDAO.registrar(producto);

        response.sendRedirect("AdminProductosServlet");

    }

    /**
     * Guarda la imagen subida dentro de web/img/productos y devuelve el
     * nombre de archivo generado, o null si no se subio ninguna imagen.
     */
    private String guardarImagen(HttpServletRequest request) throws IOException, ServletException {

        Part part = request.getPart("imagen");

        if (part == null || part.getSize() == 0) {
            return null;
        }

        String nombreOriginal = obtenerNombreArchivo(part);

        if (nombreOriginal == null || nombreOriginal.isEmpty()) {
            throw new ServletException("La imagen no tiene un nombre de archivo valido.");
        }

        int punto = nombreOriginal.lastIndexOf('.');
        if (punto < 1 || punto == nombreOriginal.length() - 1) {
            throw new ServletException("La imagen debe ser JPG o PNG.");
        }

        String extension = nombreOriginal.substring(punto + 1).toLowerCase(Locale.ROOT);
        if (!FORMATOS_PERMITIDOS.contains(extension)) {
            throw new ServletException("Solo se permiten imagenes JPG o PNG.");
        }

        String tipoContenido = part.getContentType();
        if (!"image/jpeg".equals(tipoContenido) && !"image/png".equals(tipoContenido)) {
            throw new ServletException("El tipo real del archivo no es una imagen permitida.");
        }

        BufferedImage imagen;
        try {
            imagen = ImageIO.read(part.getInputStream());
        } catch (IOException e) {
            throw new ServletException("No se pudo leer la imagen.", e);
        }

        if (imagen == null) {
            throw new ServletException("El archivo enviado no contiene una imagen valida.");
        }

        String rutaCarpeta = getServletContext().getRealPath("/img/productos");

        File carpeta = new File(rutaCarpeta);
        if (!carpeta.exists() && !carpeta.mkdirs()) {
            throw new IOException("No se pudo crear la carpeta de imagenes.");
        }

        String formatoSalida = "jpeg".equals(extension) ? "jpg" : extension;
        String nombreArchivo = "producto_" + UUID.randomUUID() + "." + formatoSalida;
        Path destino = new File(carpeta, nombreArchivo).toPath();

        if (!ImageIO.write(imagen, formatoSalida, destino.toFile())) {
            throw new ServletException("No se pudo guardar la imagen en un formato permitido.");
        }

        return nombreArchivo;

    }

    private String obtenerNombreArchivo(Part part) {

        String nombre = part.getSubmittedFileName();
        if (nombre == null) {
            return null;
        }
        Path archivo = Paths.get(nombre).getFileName();
        return archivo == null ? null : archivo.toString();

    }

}
