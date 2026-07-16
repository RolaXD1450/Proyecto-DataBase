package dao;

import model.Pago;

public interface PagoDAO {

    boolean registrar(Pago pago);

    Pago obtenerPorPedido(int idPedido);

    double totalVentas();

}
