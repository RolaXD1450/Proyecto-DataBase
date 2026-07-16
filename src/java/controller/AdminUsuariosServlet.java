package controller;

import dao.UsuarioDAO;
import daoimpl.UsuarioDAOImpl;
import factory.CreadorUsuario;
import factory.FabricaUsuario;
import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.Usuario;
import util.SeguridadPassword;

@WebServlet(name = "AdminUsuariosServlet", urlPatterns = {"/AdminUsuariosServlet"})
public class AdminUsuariosServlet extends HttpServlet {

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

        UsuarioDAO usuarioDAO = new UsuarioDAOImpl();

        String filtro = request.getParameter("tipo");
        List<Usuario> lista;

        if (filtro != null && !filtro.isEmpty()) {
            lista = usuarioDAO.listarPorTipo(Integer.parseInt(filtro));
        } else {
            lista = usuarioDAO.listar();
        }

        request.setAttribute("listaUsuarios", lista);
        request.setAttribute("filtro", filtro);

        request.getRequestDispatcher("admin_usuarios.jsp").forward(request, response);

    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        if (!esAdmin(request)) {
            response.sendRedirect("login.jsp");
            return;
        }

        UsuarioDAO usuarioDAO = new UsuarioDAOImpl();
        String accion = request.getParameter("accion");

        if ("bloquear".equals(accion)) {

            int idUsuario = Integer.parseInt(request.getParameter("idUsuario"));
            usuarioDAO.actualizarEstado(idUsuario, "BLOQUEADO");

        } else if ("desbloquear".equals(accion)) {

            int idUsuario = Integer.parseInt(request.getParameter("idUsuario"));
            usuarioDAO.actualizarEstado(idUsuario, "ACTIVO");

        } else if ("crear".equals(accion)) {

            String nombres = request.getParameter("nombres");
            String apellidos = request.getParameter("apellidos");
            String correo = request.getParameter("correo");
            String telefono = request.getParameter("telefono");
            String password = request.getParameter("password");
            int idTipoUsuario = Integer.parseInt(request.getParameter("idTipoUsuario"));

            if (idTipoUsuario != 2 && idTipoUsuario != 3) {
                response.sendRedirect("AdminUsuariosServlet?resultado=error");
                return;
            }

            try {
                SeguridadPassword.validarNuevaPassword(password);
            } catch (IllegalArgumentException e) {
                response.sendRedirect("AdminUsuariosServlet?resultado=password_invalida");
                return;
            }

            if (usuarioDAO.buscarPorCorreo(correo) != null) {

                // Ya existe una cuenta con ese correo: no se crea de
                // nuevo, y se avisa claramente en vez de fallar en
                // silencio.
                response.sendRedirect("AdminUsuariosServlet?resultado=correo_repetido");
                return;

            }

            // Patron Factory Method: se crea Cliente, Repartidor o
            // Administrador segun lo elegido en el panel.
            CreadorUsuario creador = FabricaUsuario.obtenerCreador(idTipoUsuario);
            Usuario nuevo = creador.crearUsuario(nombres, apellidos, correo,
                    SeguridadPassword.crearHash(password), telefono);
            boolean creado = usuarioDAO.registrar(nuevo);

            response.sendRedirect("AdminUsuariosServlet?resultado=" + (creado ? "creado" : "error"));
            return;

        }

        response.sendRedirect("AdminUsuariosServlet");

    }

}
