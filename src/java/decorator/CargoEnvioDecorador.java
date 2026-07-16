package decorator;

public class CargoEnvioDecorador extends DecoradorPedido {

    public static final double COSTO_ENVIO = 2.00;

    public CargoEnvioDecorador(CalculoPedido componente) {
        super(componente);
    }

    @Override
    public double calcularTotal() {
        return componente.calcularTotal() + COSTO_ENVIO;
    }

    @Override
    public String getDetalle() {
        return componente.getDetalle() + " + Envío (S/ " + String.format("%.2f", COSTO_ENVIO) + ")";
    }
}
