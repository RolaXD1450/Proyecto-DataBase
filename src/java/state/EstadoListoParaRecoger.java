package state;

public class EstadoListoParaRecoger implements EstadoPedido {

    @Override public int getId() { return 4; }
    @Override public String getNombre() { return "Listo para recoger"; }
    @Override public EstadoPedido siguiente() { return new EstadoEnCamino(); }
    @Override public boolean esFinal() { return false; }
}
