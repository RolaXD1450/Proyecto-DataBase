package controller;

import dao.PedidoDAO;
import daoimpl.PedidoDAOImpl;
import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.Pedido;
import model.Usuario;
import proxy.GestionPedido;
import proxy.GestionPedidoProxy;
import state.FabricaEstadoPedido;

@WebServlet(name = "RepartidorServlet", urlPatterns = {"/RepartidorServlet"})
public class RepartidorServlet extends HttpServlet {

    private Usuario repartidorValido(HttpServletRequest request) {

        HttpSession session = request.getSession();
        Usuario usuario = (Usuario) session.getAttribute("usuario");

        if (usuario == null || usuario.getTipoUsuario().getIdTipoUsuario() != 2) {
            return null;
        }

        return usuario;

    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Usuario repartidor = repartidorValido(request);

        if (repartidor == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        PedidoDAO pedidoDAO = new PedidoDAOImpl();

        List<Pedido> listaPedidos = pedidoDAO.listarPorRepartidor(repartidor.getIdUsuario());
        List<Pedido> listaPedidosDisponibles = pedidoDAO.listarSinAsignar();

        request.setAttribute("listaPedidos", listaPedidos);
        request.setAttribute("listaPedidosDisponibles", listaPedidosDisponibles);
        request.setAttribute("listaEstados", FabricaEstadoPedido.listarTodos());

        request.getRequestDispatcher("repartidor.jsp").forward(request, response);

    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Usuario repartidor = repartidorValido(request);

        if (repartidor == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        String accion = request.getParameter("accion");
        int idPedido = Integer.parseInt(request.getParameter("idPedido"));

        // Patron Proxy: valida que quien cambia el estado o toma el
        // pedido sea el repartidor (o admin) antes de delegar al
        // objeto real.
        GestionPedido gestion = new GestionPedidoProxy();

        if ("tomarPedido".equals(accion)) {

            // El repartidor se autoasigna un pedido de la lista de
            // disponibles. Si otro repartidor ya se lo quedo justo
            // antes, la asignacion simplemente no ocurre (ver
            // PedidoDAOImpl.autoasignar).
            gestion.autoasignarPedido(idPedido, repartidor);

        } else {

            int idEstadoPedido = Integer.parseInt(request.getParameter("idEstadoPedido"));
            gestion.cambiarEstado(idPedido, idEstadoPedido, repartidor);

        }

        response.sendRedirect("RepartidorServlet");

    }

}
