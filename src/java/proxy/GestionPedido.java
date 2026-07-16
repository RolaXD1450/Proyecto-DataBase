package proxy;

import model.Usuario;

public interface GestionPedido {

    boolean cambiarEstado(int idPedido, int idEstadoPedido, Usuario solicitante);

    boolean asignarRepartidor(int idPedido, int idUsuarioRepartidor, Usuario solicitante);


    boolean autoasignarPedido(int idPedido, Usuario solicitante);

    boolean deshacerEstado(int idPedido, Usuario solicitante);

}
