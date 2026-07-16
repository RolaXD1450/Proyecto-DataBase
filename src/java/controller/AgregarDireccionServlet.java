/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import dao.DireccionUsuarioDAO;
import daoimpl.DireccionUsuarioDAOImpl;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import model.DireccionUsuario;
import model.Usuario;

/**
 *
 * @author ARIANNA01
 */
@WebServlet(name = "AgregarDireccionServlet", urlPatterns = {"/AgregarDireccionServlet"})
public class AgregarDireccionServlet extends HttpServlet {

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
            out.println("<title>Servlet AgregarDireccionServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet AgregarDireccionServlet at " + request.getContextPath() + "</h1>");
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

        HttpSession session = request.getSession();

        Usuario usuario = (Usuario) session.getAttribute("usuario");

        if (usuario == null) {

            response.sendRedirect("login.jsp");
            return;

        }

        DireccionUsuario direccion = new DireccionUsuario();

        direccion.setIdUsuario(usuario.getIdUsuario());

        direccion.setTipoDireccion(request.getParameter("tipoDireccion"));

        direccion.setDireccion(request.getParameter("direccion"));

        direccion.setReferencia(request.getParameter("referencia"));

        direccion.setInstrucciones(request.getParameter("instrucciones"));

        DireccionUsuarioDAO dao = new DireccionUsuarioDAOImpl();

        boolean registrado = dao.registrar(direccion);

        if (registrado) {

            response.sendRedirect("DireccionServlet");

        } else {

            response.sendRedirect("direccion.jsp");

        }

    }

}

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
  