package state;


public class FabricaEstadoCuenta {

    public static EstadoCuenta obtener(String estado) {

        if ("BLOQUEADO".equalsIgnoreCase(estado)) {
            return new CuentaBloqueada();
        }

        return new CuentaActiva();

    }
}
