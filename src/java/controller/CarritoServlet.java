
package controller;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import jakarta.servlet.http.HttpSession;
import java.util.ArrayList;
import java.util.List;
import model.ItemCarrito;

import dao.ProductoDAO;
import daoimpl.ProductoDAOImpl;
import model.Producto;
/**
 *
 * @author ARIANNA01
 */
@WebServlet(name = "CarritoServlet", urlPatterns = {"/CarritoServlet"})
public class CarritoServlet extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet CarritoServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet CarritoServlet at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

       int idProducto = Integer.parseInt(request.getParameter("idProducto"));
       
       ProductoDAO productoDAO = new ProductoDAOImpl();

Producto producto = productoDAO.obtenerPorId(idProducto);

if (producto == null) {

    response.sendRedirect("ProductoServlet");
    return;

}
       HttpSession session = request.getSession();

       List<ItemCarrito> carrito = (List<ItemCarrito>) session.getAttribute("carrito");

       if (carrito == null) {

           carrito = new ArrayList<>();

        }

        boolean existe = false;

        for (ItemCarrito item : carrito) {

            if (item.getIdProducto() == idProducto) {

                item.setCantidad(item.getCantidad() + 1);

                existe = true;

                break;

            }

        }

        if (!existe) {
            
            ItemCarrito item = new ItemCarrito();
            
             item.setIdProducto(producto.getIdProducto());
             item.setNombre(producto.getNombre());
             item.setPrecio(producto.getPrecio());
             item.setCantidad(1);

             item.setImagen(producto.getImagen());
             item.setNombreRestaurante(producto.getNombreRestaurante());
             item.setCalificacion(producto.getCalificacion());
             item.setTiempoEntregaPromedio(producto.getTiempoEntregaPromedio());
             item.setIdRestaurante(producto.getIdRestaurante());
            carrito.add(item);

        }

        session.setAttribute("carrito", carrito);

        response.sendRedirect("ProductoServlet");
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
