package state;

public class EstadoCancelado implements EstadoPedido {

    @Override public int getId() { return 7; }
    @Override public String getNombre() { return "Cancelado"; }
    @Override public EstadoPedido siguiente() { return this; }
    @Override public boolean esFinal() { return true; }
}
