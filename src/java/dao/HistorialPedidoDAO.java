package dao;

import java.util.List;
import memento.EstadoPedidoMemento;

public interface HistorialPedidoDAO {

    boolean registrar(int idPedido, int idEstadoPedido, String nombreEstado);

    List<EstadoPedidoMemento> listarPorPedido(int idPedido);

}
