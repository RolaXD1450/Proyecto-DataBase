package proxy;

import dao.PedidoDAO;
import daoimpl.PedidoDAOImpl;
import memento.CuidadorHistorialPedido;
import memento.EstadoPedidoMemento;
import model.Pedido;
import model.Usuario;
import state.EstadoPedido;
import state.FabricaEstadoPedido;


public class GestionPedidoReal implements GestionPedido {

    private final PedidoDAO pedidoDAO = new PedidoDAOImpl();
    private final CuidadorHistorialPedido historial = new CuidadorHistorialPedido();

    @Override
    public boolean cambiarEstado(int idPedido, int idEstadoPedido, Usuario solicitante) {

        Pedido pedido = pedidoDAO.obtenerPorId(idPedido);
        if (pedido == null || !puedeCambiarEstado(pedido, idEstadoPedido, solicitante)) {
            return false;
        }

        boolean ok = pedidoDAO.actualizarEstado(idPedido, idEstadoPedido);

        if (ok) {
            EstadoPedido estado = FabricaEstadoPedido.obtenerPorId(idEstadoPedido);
            historial.guardar(idPedido, estado.getId(), estado.getNombre());
        }

        return ok;

    }

    private boolean puedeCambiarEstado(Pedido pedido, int idEstadoNuevo, Usuario solicitante) {
        int tipoUsuario = solicitante.getTipoUsuario().getIdTipoUsuario();
        EstadoPedido estadoActual = FabricaEstadoPedido.obtenerPorId(pedido.getIdEstadoPedido());

        if (estadoActual.esFinal()) {
            return false;
        }

        boolean esSiguienteEstado = estadoActual.siguiente().getId() == idEstadoNuevo;
        boolean esCancelacionPermitida = idEstadoNuevo == 7
                && pedido.getIdEstadoPedido() <= 3;

        if (!esSiguienteEstado && !esCancelacionPermitida) {
            return false;
        }

        if (tipoUsuario == 3) {
            return true;
        }

        return tipoUsuario == 2
                && pedido.getIdUsuarioRepartidor() != null
                && pedido.getIdUsuarioRepartidor() == solicitante.getIdUsuario()
                && (idEstadoNuevo == 5 || idEstadoNuevo == 6);
    }

    @Override
    public boolean asignarRepartidor(int idPedido, int idUsuarioRepartidor, Usuario solicitante) {
        return pedidoDAO.asignarRepartidor(idPedido, idUsuarioRepartidor);
    }

    @Override
    public boolean autoasignarPedido(int idPedido, Usuario solicitante) {
        return pedidoDAO.autoasignar(idPedido, solicitante.getIdUsuario());
    }

    @Override
    public boolean deshacerEstado(int idPedido, Usuario solicitante) {

        EstadoPedidoMemento anterior = historial.obtenerEstadoAnterior(idPedido);

        if (anterior == null) {
            return false;
        }

        boolean ok = pedidoDAO.actualizarEstado(idPedido, anterior.getIdEstadoPedido());

        if (ok) {
            historial.guardar(idPedido, anterior.getIdEstadoPedido(), anterior.getNombreEstado());
        }

        return ok;

    }
}
