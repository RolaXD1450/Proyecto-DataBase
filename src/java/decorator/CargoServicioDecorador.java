package decorator;

public class CargoServicioDecorador extends DecoradorPedido {

    public static final double COSTO_SERVICIO = 1.60;

    public CargoServicioDecorador(CalculoPedido componente) {
        super(componente);
    }

    @Override
    public double calcularTotal() {
        return componente.calcularTotal() + COSTO_SERVICIO;
    }

    @Override
    public String getDetalle() {
        return componente.getDetalle() + " + Servicio (S/ " + String.format("%.2f", COSTO_SERVICIO) + ")";
    }
}
