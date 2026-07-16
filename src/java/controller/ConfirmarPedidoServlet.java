package controller;

import dao.DetallePedidoDAO;
import dao.DireccionUsuarioDAO;
import dao.HistorialPedidoDAO;
import dao.PagoDAO;
import dao.PedidoDAO;

import daoimpl.DetallePedidoDAOImpl;
import daoimpl.DireccionUsuarioDAOImpl;
import daoimpl.HistorialPedidoDAOImpl;
import daoimpl.PagoDAOImpl;
import daoimpl.PedidoDAOImpl;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Connection;
import java.util.List;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import model.DetallePedido;
import model.DireccionUsuario;
import model.ItemCarrito;
import model.Pago;
import model.Pedido;
import model.Usuario;
import singleton.ConexionBD;
import util.CalculadoraPedido;

/**
 * @author ARIANNA01
 */
@WebServlet(name = "ConfirmarPedidoServlet", urlPatterns = {"/ConfirmarPedidoServlet"})
public class ConfirmarPedidoServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        Usuario usuario = (Usuario) session.getAttribute("usuario");

        if (usuario == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        @SuppressWarnings("unchecked")
        List<ItemCarrito> carrito = (List<ItemCarrito>) session.getAttribute("carrito");

        if (carrito == null || carrito.isEmpty()) {
            response.sendRedirect("carrito.jsp");
            return;
        }

        int idDireccionUsuario;
        int idMetodoPago;
        try {
            idDireccionUsuario = Integer.parseInt(request.getParameter("idDireccionUsuario"));
            idMetodoPago = Integer.parseInt(request.getParameter("metodoPago"));
        } catch (NumberFormatException e) {
            mostrarError(request, response, "Los datos de pago no son validos.");
            return;
        }

        DireccionUsuarioDAO direccionDAO = new DireccionUsuarioDAOImpl();
        DireccionUsuario direccion = direccionDAO.obtenerPorId(idDireccionUsuario);
        if (direccion == null || direccion.getIdUsuario() != usuario.getIdUsuario()) {
            mostrarError(request, response, "La direccion seleccionada no te pertenece.");
            return;
        }

        if (idMetodoPago < 1 || idMetodoPago > 4) {
            mostrarError(request, response, "El metodo de pago no es valido.");
            return;
        }

        BigDecimal subtotal = BigDecimal.ZERO;
        for (ItemCarrito item : carrito) {
            if (item.getCantidad() <= 0 || item.getPrecio() < 0) {
                mostrarError(request, response, "El carrito contiene datos no validos.");
                return;
            }
            subtotal = subtotal.add(BigDecimal.valueOf(item.getPrecio())
                    .multiply(BigDecimal.valueOf(item.getCantidad())));
        }

        BigDecimal total = subtotal
                .add(BigDecimal.valueOf(CalculadoraPedido.costoEnvio()))
                .add(BigDecimal.valueOf(CalculadoraPedido.costoServicio()))
                .setScale(2, RoundingMode.HALF_UP);

        int idPedido;
        try (Connection conexion = ConexionBD.abrirConexion()) {
            conexion.setAutoCommit(false);
            try {
                Pedido pedido = new Pedido();
                pedido.setTotal(total.doubleValue());
                pedido.setIdUsuario(usuario.getIdUsuario());
                pedido.setIdDireccionUsuario(idDireccionUsuario);
                pedido.setIdRestaurante(carrito.get(0).getIdRestaurante());
                pedido.setIdEstadoPedido(1);
                pedido.setIdUsuarioRepartidor(null);

                PedidoDAO pedidoDAO = new PedidoDAOImpl(conexion);
                idPedido = pedidoDAO.registrar(pedido);
                if (idPedido == 0) {
                    throw new IllegalStateException("No se pudo guardar el pedido.");
                }

                DetallePedidoDAO detalleDAO = new DetallePedidoDAOImpl(conexion);
                for (ItemCarrito item : carrito) {
                    DetallePedido detalle = new DetallePedido();
                    detalle.setIdPedido(idPedido);
                    detalle.setIdProducto(item.getIdProducto());
                    detalle.setCantidad(item.getCantidad());
                    detalle.setPrecioUnitario(item.getPrecio());

                    if (!detalleDAO.registrar(detalle)) {
                        throw new IllegalStateException("No se pudo guardar el detalle del pedido.");
                    }
                }

                Pago pago = new Pago();
                pago.setIdPedido(idPedido);
                pago.setIdMetodoPago(idMetodoPago);
                pago.setMonto(total.doubleValue());
                pago.setEstadoPago("COMPLETADO");

                PagoDAO pagoDAO = new PagoDAOImpl(conexion);
                if (!pagoDAO.registrar(pago)) {
                    throw new IllegalStateException("No se pudo guardar el pago.");
                }

                HistorialPedidoDAO historialDAO = new HistorialPedidoDAOImpl(conexion);
                if (!historialDAO.registrar(idPedido, 1, "Pendiente")) {
                    throw new IllegalStateException("No se pudo guardar el historial.");
                }

                conexion.commit();
            } catch (Exception e) {
                conexion.rollback();
                throw e;
            }
        } catch (Exception e) {
            System.out.println("[YaGo] Error al confirmar pedido: " + e.getMessage());
            mostrarError(request, response, "No se pudo confirmar el pedido. Intenta nuevamente.");
            return;
        }

        session.removeAttribute("carrito");
        response.sendRedirect("pedidos.jsp?confirmado=" + idPedido);

    }

    private void mostrarError(HttpServletRequest request, HttpServletResponse response,
            String mensaje) throws ServletException, IOException {
        request.setAttribute("mensaje", mensaje);
        request.getRequestDispatcher("pago.jsp").forward(request, response);
    }

}
