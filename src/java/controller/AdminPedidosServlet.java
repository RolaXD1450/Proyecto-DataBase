package controller;

import dao.PedidoDAO;
import dao.UsuarioDAO;
import daoimpl.PedidoDAOImpl;
import daoimpl.UsuarioDAOImpl;
import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import memento.CuidadorHistorialPedido;
import model.Pedido;
import model.Usuario;
import proxy.GestionPedido;
import proxy.GestionPedidoProxy;
import state.FabricaEstadoPedido;

@WebServlet(name = "AdminPedidosServlet", urlPatterns = {"/AdminPedidosServlet"})
public class AdminPedidosServlet extends HttpServlet {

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

        String verHistorial = request.getParameter("historial");

        if (verHistorial != null) {

            CuidadorHistorialPedido historial = new CuidadorHistorialPedido();
            request.setAttribute("historialPedido", historial.obtenerHistorial(Integer.parseInt(verHistorial)));
            request.setAttribute("idPedidoHistorial", verHistorial);

        }

        PedidoDAO pedidoDAO = new PedidoDAOImpl();
        UsuarioDAO usuarioDAO = new UsuarioDAOImpl();

        List<Pedido> listaPedidos = pedidoDAO.listarTodos();
        List<Usuario> listaRepartidores = usuarioDAO.listarPorTipo(2);

        request.setAttribute("listaPedidos", listaPedidos);
        request.setAttribute("listaRepartidores", listaRepartidores);
        request.setAttribute("listaEstados", FabricaEstadoPedido.listarTodos());

        request.getRequestDispatcher("admin_pedidos.jsp").forward(request, response);

    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        if (!esAdmin(request)) {
            response.sendRedirect("login.jsp");
            return;
        }

        HttpSession session = request.getSession();
        Usuario solicitante = (Usuario) session.getAttribute("usuario");

        // Patron Proxy: la propia gestion del pedido valida permisos
        // antes de tocar la base de datos.
        GestionPedido gestion = new GestionPedidoProxy();

        String accion = request.getParameter("accion");
        int idPedido = Integer.parseInt(request.getParameter("idPedido"));

        if ("cambiarEstado".equals(accion)) {

            int idEstadoPedido = Integer.parseInt(request.getParameter("idEstadoPedido"));
            gestion.cambiarEstado(idPedido, idEstadoPedido, solicitante);

        } else if ("asignarRepartidor".equals(accion)) {

            int idUsuarioRepartidor = Integer.parseInt(request.getParameter("idUsuarioRepartidor"));
            gestion.asignarRepartidor(idPedido, idUsuarioRepartidor, solicitante);

        } else if ("deshacer".equals(accion)) {

            gestion.deshacerEstado(idPedido, solicitante);

        }

        response.sendRedirect("AdminPedidosServlet");

    }

}
