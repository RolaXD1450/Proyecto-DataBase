package decorator;

public class CalculoBase implements CalculoPedido {

    private final double subtotal;

    public CalculoBase(double subtotal) {
        this.subtotal = subtotal;
    }

    @Override
    public double calcularTotal() {
        return subtotal;
    }

    @Override
    public String getDetalle() {
        return "Subtotal";
    }
}
