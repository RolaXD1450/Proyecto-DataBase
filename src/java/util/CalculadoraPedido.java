package util;

import decorator.CalculoBase;
import decorator.CalculoPedido;
import decorator.CargoEnvioDecorador;
import decorator.CargoServicioDecorador;

/**
 * Punto unico donde se arma el CalculoPedido (patron Decorator) para
 * que carrito, pago y la confirmacion del pedido siempre calculen el
 * mismo total.
 */
public class CalculadoraPedido {

    public static CalculoPedido construir(double subtotal) {

        CalculoPedido calculo = new CalculoBase(subtotal);
        calculo = new CargoEnvioDecorador(calculo);
        calculo = new CargoServicioDecorador(calculo);

        return calculo;

    }

    public static double calcularTotal(double subtotal) {
        return construir(subtotal).calcularTotal();
    }

    public static double costoEnvio() {
        return CargoEnvioDecorador.COSTO_ENVIO;
    }

    public static double costoServicio() {
        return CargoServicioDecorador.COSTO_SERVICIO;
    }
}
