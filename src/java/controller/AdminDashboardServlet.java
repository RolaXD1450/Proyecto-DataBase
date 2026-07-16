package controller;

import dao.ReporteDAO;
import daoimpl.ReporteDAOImpl;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.ProductoVendido;
import model.Usuario;
import report.ComponenteReporte;
import report.ReporteCompuesto;
import report.ReporteSimple;

@WebServlet(name = "AdminDashboardServlet", urlPatterns = {"/AdminDashboardServlet"})
public class AdminDashboardServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        Usuario usuario = (Usuario) session.getAttribute("usuario");

        if (usuario == null || usuario.getTipoUsuario().getIdTipoUsuario() != 3) {
            response.sendRedirect("login.jsp");
            return;
        }

        ReporteDAO reporteDAO = new ReporteDAOImpl();

        double totalVentas = reporteDAO.totalVentas();
        int totalPedidos = reporteDAO.totalPedidos();
        int totalUsuarios = reporteDAO.totalUsuarios();
        List<ProductoVendido> masVendidos = reporteDAO.productosMasVendidos(5);
        Map<String, Integer> pedidosPorEstado = reporteDAO.pedidosPorEstado();

        String productoEstrella = masVendidos.isEmpty()
                ? "Aún no hay ventas"
                : masVendidos.get(0).getNombre() + " (" + masVendidos.get(0).getCantidadVendida() + " vendidos)";

        // Patron Composite: armamos el dashboard combinando varios
        // sub-reportes (hojas) dentro de un reporte compuesto.
        ReporteCompuesto raiz = new ReporteCompuesto("Resumen general");

        raiz.agregar(new ReporteSimple("Ventas totales", "S/ " + String.format("%.2f", totalVentas), "fa-sack-dollar"));
        raiz.agregar(new ReporteSimple("Pedidos totales", String.valueOf(totalPedidos), "fa-receipt"));
        raiz.agregar(new ReporteSimple("Usuarios registrados", String.valueOf(totalUsuarios), "fa-users"));
        raiz.agregar(new ReporteSimple("Producto más vendido", productoEstrella, "fa-star"));

        ReporteCompuesto grupoEstados = new ReporteCompuesto("Pedidos por estado");

        for (Map.Entry<String, Integer> entrada : pedidosPorEstado.entrySet()) {
            grupoEstados.agregar(new ReporteSimple(entrada.getKey(), String.valueOf(entrada.getValue()), "fa-truck"));
        }

        ComponenteReporte reporteFinal = new ReporteCompuesto("Panel de administración")
                .agregar(raiz)
                .agregar(grupoEstados);

        request.setAttribute("reporteHtml", reporteFinal.generarHtml());
        request.setAttribute("masVendidos", masVendidos);

        request.getRequestDispatcher("admin_dashboard.jsp").forward(request, response);

    }

}
