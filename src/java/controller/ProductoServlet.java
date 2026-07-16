package controller;

import dao.ProductoDAO;
import daoimpl.ProductoDAOImpl;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.List;
import model.Producto;

/**
 * @author ARIANNA01
 */
@WebServlet(name = "ProductoServlet", urlPatterns = {"/ProductoServlet"})
public class ProductoServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        ProductoDAO dao = new ProductoDAOImpl();

        String busqueda = request.getParameter("q");

        List<Producto> listaProductos;

        if (busqueda != null && !busqueda.trim().isEmpty()) {
            listaProductos = dao.buscarProductos(busqueda.trim());
            request.setAttribute("busqueda", busqueda.trim());
        } else {
            listaProductos = dao.listarProductos();
        }

        request.setAttribute("listaProductos", listaProductos);

        request.getRequestDispatcher("inicio.jsp").forward(request, response);

    }

}
