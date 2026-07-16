package decorator;

public class DescuentoCuponDecorador extends DecoradorPedido {

    private final double porcentajeDescuento;

    public DescuentoCuponDecorador(CalculoPedido componente, double porcentajeDescuento) {
        super(componente);
        this.porcentajeDescuento = porcentajeDescuento;
    }

    @Override
    public double calcularTotal() {
        double total = componente.calcularTotal();
        return total - (total * porcentajeDescuento);
    }

    @Override
    public String getDetalle() {
        return componente.getDetalle() + " - Descuento (" + (porcentajeDescuento * 100) + "%)";
    }
}
