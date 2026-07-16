package state;

public class EstadoConfirmado implements EstadoPedido {

    @Override public int getId() { return 2; }
    @Override public String getNombre() { return "Confirmado"; }
    @Override public EstadoPedido siguiente() { return new EstadoPreparando(); }
    @Override public boolean esFinal() { return false; }
}
