package controller;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import dao.UsuarioDAO;
import daoimpl.UsuarioDAOImpl;
import factory.CreadorUsuario;
import factory.FabricaUsuario;
import model.Usuario;
import util.SeguridadPassword;

/**
 * @author ARIANNA01
 */
@WebServlet(name = "RegistroServlet", urlPatterns = {"/RegistroServlet"})
public class RegistroServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect("registro.jsp");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String nombres = request.getParameter("nombres");
        String apellidos = request.getParameter("apellidos");
        String correo = request.getParameter("correo");
        String telefono = request.getParameter("telefono");
        String password = request.getParameter("password");
        String confirmarPassword = request.getParameter("confirmarPassword");
        int idTipoUsuario = Integer.parseInt(request.getParameter("idTipoUsuario"));

        // El registro publico solo permite Cliente (1) o Repartidor (2).
        // La cuenta de Administrador (3) se crea desde el panel de admin.
        if (idTipoUsuario != 1 && idTipoUsuario != 2) {

            request.setAttribute("mensaje", "Tipo de usuario no válido.");
            request.getRequestDispatcher("registro.jsp").forward(request, response);
            return;

        }

        if (!password.equals(confirmarPassword)) {

            request.setAttribute("mensaje", "Las contraseñas no coinciden.");
            request.getRequestDispatcher("registro.jsp").forward(request, response);
            return;

        }

        try {
            SeguridadPassword.validarNuevaPassword(password);
        } catch (IllegalArgumentException e) {
            request.setAttribute("mensaje", e.getMessage());
            request.getRequestDispatcher("registro.jsp").forward(request, response);
            return;
        }

        UsuarioDAO usuarioDAO = new UsuarioDAOImpl();

        if (usuarioDAO.buscarPorCorreo(correo) != null) {

            request.setAttribute("mensaje", "Ya existe una cuenta registrada con ese correo.");
            request.getRequestDispatcher("registro.jsp").forward(request, response);
            return;

        }

        // Patron Factory Method: el Creador adecuado arma el Usuario
        // (Cliente o Repartidor) segun el tipo elegido.
        CreadorUsuario creador = FabricaUsuario.obtenerCreador(idTipoUsuario);
        Usuario usuario = creador.crearUsuario(nombres, apellidos, correo,
                SeguridadPassword.crearHash(password), telefono);

        boolean registrado = usuarioDAO.registrar(usuario);

        if (registrado) {

            request.setAttribute("mensajeExito", "Cuenta creada con éxito. Ya puedes iniciar sesión.");
            request.getRequestDispatcher("login.jsp").forward(request, response);

        } else {

            request.setAttribute("mensaje", "No se pudo registrar el usuario.");
            request.getRequestDispatcher("registro.jsp").forward(request, response);

        }

    }

}
