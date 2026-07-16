package proxy;

import model.Usuario;

public class GestionPedidoProxy implements GestionPedido {

    private final GestionPedido real = new GestionPedidoReal();

    private boolean tienePermiso(Usuario solicitante) {

        if (solicitante == null || solicitante.getTipoUsuario() == null) {
            return false;
        }

        int idTipo = solicitante.getTipoUsuario().getIdTipoUsuario();

        return idTipo == 2 || idTipo == 3;

    }

    @Override
    public boolean cambiarEstado(int idPedido, int idEstadoPedido, Usuario solicitante) {

        if (!tienePermiso(solicitante) || idPedido <= 0) {
            return false;
        }

        return real.cambiarEstado(idPedido, idEstadoPedido, solicitante);

    }

    @Override
    public boolean asignarRepartidor(int idPedido, int idUsuarioRepartidor, Usuario solicitante) {

        // Solo el administrador asigna repartidores.
        if (solicitante == null || solicitante.getTipoUsuario() == null
                || solicitante.getTipoUsuario().getIdTipoUsuario() != 3) {
            return false;
        }

        return real.asignarRepartidor(idPedido, idUsuarioRepartidor, solicitante);

    }

    @Override
    public boolean autoasignarPedido(int idPedido, Usuario solicitante) {

        // Solo un Repartidor puede tomar un pedido para si mismo.
        if (solicitante == null || solicitante.getTipoUsuario() == null
                || solicitante.getTipoUsuario().getIdTipoUsuario() != 2) {
            return false;
        }

        return real.autoasignarPedido(idPedido, solicitante);

    }

    @Override
    public boolean deshacerEstado(int idPedido, Usuario solicitante) {

        if (solicitante == null || solicitante.getTipoUsuario() == null
                || solicitante.getTipoUsuario().getIdTipoUsuario() != 3) {
            return false;
        }

        return real.deshacerEstado(idPedido, solicitante);

    }
}
