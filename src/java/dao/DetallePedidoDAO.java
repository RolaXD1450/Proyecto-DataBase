package dao;

import java.util.List;
import model.DetallePedido;

public interface DetallePedidoDAO {

    boolean registrar(DetallePedido detalle);

    List<DetallePedido> listarPorPedido(int idPedido);

}
