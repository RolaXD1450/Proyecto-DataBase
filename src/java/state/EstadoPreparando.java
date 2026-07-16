package state;

public class EstadoPreparando implements EstadoPedido {

    @Override public int getId() { return 3; }
    @Override public String getNombre() { return "Preparando"; }
    @Override public EstadoPedido siguiente() { return new EstadoListoParaRecoger(); }
    @Override public boolean esFinal() { return false; }
}
