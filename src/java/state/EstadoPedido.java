package state;

/**
 * Patron State: representa el estado del ciclo de vida de un Pedido
 * (Pendiente -> En preparacion -> En camino -> Entregado), o Cancelado.
 */
public interface EstadoPedido {

    int getId();

    String getNombre();

    EstadoPedido siguiente();

    boolean esFinal();

}
