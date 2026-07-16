package memento;

import java.sql.Timestamp;


public class EstadoPedidoMemento {

    private final int idPedido;
    private final int idEstadoPedido;
    private final String nombreEstado;
    private final Timestamp fecha;

    public EstadoPedidoMemento(int idPedido, int idEstadoPedido, String nombreEstado, Timestamp fecha) {
        this.idPedido = idPedido;
        this.idEstadoPedido = idEstadoPedido;
        this.nombreEstado = nombreEstado;
        this.fecha = fecha;
    }

    public int getIdPedido() { return idPedido; }
    public int getIdEstadoPedido() { return idEstadoPedido; }
    public String getNombreEstado() { return nombreEstado; }
    public Timestamp getFecha() { return fecha; }
}
