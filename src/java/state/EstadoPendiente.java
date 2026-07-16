package state;

public class EstadoPendiente implements EstadoPedido {

    @Override public int getId() { return 1; }
    @Override public String getNombre() { return "Pendiente"; }
    @Override public EstadoPedido siguiente() { return new EstadoConfirmado(); }
    @Override public boolean esFinal() { return false; }
}
