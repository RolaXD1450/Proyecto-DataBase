package state;

public class EstadoEnCamino implements EstadoPedido {

    @Override public int getId() { return 5; }
    @Override public String getNombre() { return "En camino"; }
    @Override public EstadoPedido siguiente() { return new EstadoEntregado(); }
    @Override public boolean esFinal() { return false; }
}
