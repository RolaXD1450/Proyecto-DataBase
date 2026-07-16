package state;

public class EstadoEntregado implements EstadoPedido {

    @Override public int getId() { return 6; }
    @Override public String getNombre() { return "Entregado"; }
    @Override public EstadoPedido siguiente() { return this; }
    @Override public boolean esFinal() { return true; }
}
