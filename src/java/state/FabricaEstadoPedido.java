package state;

public class FabricaEstadoPedido {


    public static EstadoPedido obtenerPorId(int idEstadoPedido) {

        switch (idEstadoPedido) {
            case 1: return new EstadoPendiente();
            case 2: return new EstadoConfirmado();
            case 3: return new EstadoPreparando();
            case 4: return new EstadoListoParaRecoger();
            case 5: return new EstadoEnCamino();
            case 6: return new EstadoEntregado();
            case 7: return new EstadoCancelado();
            default: return new EstadoPendiente();
        }

    }

    public static java.util.List<EstadoPedido> listarTodos() {

        java.util.List<EstadoPedido> lista = new java.util.ArrayList<>();
        lista.add(new EstadoPendiente());
        lista.add(new EstadoConfirmado());
        lista.add(new EstadoPreparando());
        lista.add(new EstadoListoParaRecoger());
        lista.add(new EstadoEnCamino());
        lista.add(new EstadoEntregado());
        lista.add(new EstadoCancelado());
        return lista;

    }
}
