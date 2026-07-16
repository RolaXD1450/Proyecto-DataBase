package dao;

import java.util.List;
import model.Pedido;

public interface PedidoDAO {

    int registrar(Pedido pedido);

    Pedido obtenerPorId(int idPedido);

    List<Pedido> listarPorUsuario(int idUsuario);

    List<Pedido> listarPorRepartidor(int idUsuarioRepartidor);

    List<Pedido> listarTodos();

    /**
     * Pedidos que todavia no tienen repartidor asignado (para que un
     * repartidor pueda elegir cual tomar).
     */
    List<Pedido> listarSinAsignar();

    boolean actualizarEstado(int idPedido, int idEstadoPedido);

    boolean asignarRepartidor(int idPedido, int idUsuarioRepartidor);

    /**
     * Asignacion atomica: solo asigna si el pedido AUN no tiene
     * repartidor (evita que dos repartidores se queden con el mismo
     * pedido al hacer clic casi al mismo tiempo).
     */
    boolean autoasignar(int idPedido, int idUsuarioRepartidor);

}
