package decorator;

/**
 * Patron Decorator: permite ir agregando cargos (envio, servicio,
 * descuentos) al costo base del pedido sin modificar la clase original.
 */
public interface CalculoPedido {

    double calcularTotal();

    String getDetalle();

}
