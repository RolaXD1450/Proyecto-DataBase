package decorator;

public abstract class DecoradorPedido implements CalculoPedido {

    protected final CalculoPedido componente;

    public DecoradorPedido(CalculoPedido componente) {
        this.componente = componente;
    }
}
