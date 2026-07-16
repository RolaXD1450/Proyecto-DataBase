package memento;

import dao.HistorialPedidoDAO;
import daoimpl.HistorialPedidoDAOImpl;
import java.util.List;


public class CuidadorHistorialPedido {

    private final HistorialPedidoDAO historialDAO;

    public CuidadorHistorialPedido() {
        this.historialDAO = new HistorialPedidoDAOImpl();
    }

    public void guardar(int idPedido, int idEstadoPedido, String nombreEstado) {
        historialDAO.registrar(idPedido, idEstadoPedido, nombreEstado);
    }

    public List<EstadoPedidoMemento> obtenerHistorial(int idPedido) {
        return historialDAO.listarPorPedido(idPedido);
    }

    /**
     * Devuelve el estado anterior al actual (el penultimo memento
     * guardado), o null si no existe historial suficiente para deshacer.
     */
    public EstadoPedidoMemento obtenerEstadoAnterior(int idPedido) {

        List<EstadoPedidoMemento> historial = obtenerHistorial(idPedido);

        if (historial.size() < 2) {
            return null;
        }

        return historial.get(historial.size() - 2);

    }
}
