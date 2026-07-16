package controller;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import dao.UsuarioDAO;
import daoimpl.UsuarioDAOImpl;
import model.Usuario;
import state.EstadoCuenta;
import state.FabricaEstadoCuenta;
import util.SeguridadPassword;

/**
 * @author ARIANNA01
 */
@WebServlet(name = "LoginServlet", urlPatterns = {"/LoginServlet"})
public class LoginServlet extends HttpServlet {

    private static final int MAX_INTENTOS = 3;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect("login.jsp");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String correo = request.getParameter("correo");
        String password = request.getParameter("password");

        UsuarioDAO usuarioDAO = new UsuarioDAOImpl();

        Usuario usuario = usuarioDAO.buscarPorCorreo(correo);

        if (usuario == null) {

            request.setAttribute("mensaje", "Correo o contraseña incorrectos.");
            request.getRequestDispatcher("login.jsp").forward(request, response);
            return;

        }

        // Patron State: el comportamiento de "puede iniciar sesion" depende
        // del estado actual de la cuenta (activa o bloqueada).
        EstadoCuenta estadoCuenta = FabricaEstadoCuenta.obtener(usuario.getEstado());

        if (!estadoCuenta.puedeIniciarSesion()) {

            request.setAttribute("mensaje",
                    "Tu cuenta está bloqueada por varios intentos fallidos. "
                    + "Pide a un administrador que la desbloquee.");
            request.getRequestDispatcher("login.jsp").forward(request, response);
            return;

        }

        boolean passwordCorrecta;

        if (SeguridadPassword.esHashActual(usuario.getPassword())) {
            passwordCorrecta = SeguridadPassword.verificar(password, usuario.getPassword());
        } else {
            // Transicion temporal: una cuenta antigua solo se convierte a hash
            // despues de que su propietario demuestre conocer su clave actual.
            passwordCorrecta = usuario.getPassword().equals(password);
            if (passwordCorrecta) {
                usuarioDAO.actualizarPassword(usuario.getIdUsuario(),
                        SeguridadPassword.crearHashParaMigracion(password));
            }
        }

        if (!passwordCorrecta) {

            usuarioDAO.incrementarIntentosFallidos(usuario.getIdUsuario());

            int intentos = usuario.getIntentosFallidos() + 1;

            if (intentos >= MAX_INTENTOS) {

                usuarioDAO.actualizarEstado(usuario.getIdUsuario(), "BLOQUEADO");
                request.setAttribute("mensaje",
                        "Tu cuenta ha sido bloqueada por 3 intentos fallidos. "
                        + "Pide a un administrador que la desbloquee.");

            } else {

                int restantes = MAX_INTENTOS - intentos;
                request.setAttribute("mensaje",
                        "Correo o contraseña incorrectos. Te quedan " + restantes
                        + " intento(s) antes de que se bloquee tu cuenta.");

            }

            request.getRequestDispatcher("login.jsp").forward(request, response);
            return;

        }

        // Login correcto: reiniciamos los intentos fallidos.
        usuarioDAO.resetearIntentosFallidos(usuario.getIdUsuario());
        usuario.setIntentosFallidos(0);

        HttpSession anterior = request.getSession(false);
        if (anterior != null) {
            anterior.invalidate();
        }

        HttpSession sesion = request.getSession(true);
        sesion.setMaxInactiveInterval(30 * 60);
        sesion.setAttribute("usuario", usuario);

        int idTipoUsuario = usuario.getTipoUsuario().getIdTipoUsuario();

        if (idTipoUsuario == 3) {
            response.sendRedirect("AdminDashboardServlet");
        } else if (idTipoUsuario == 2) {
            response.sendRedirect("RepartidorServlet");
        } else {
            response.sendRedirect("ProductoServlet");
        }

    }

}
