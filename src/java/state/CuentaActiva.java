package state;

public class CuentaActiva implements EstadoCuenta {

    @Override
    public boolean puedeIniciarSesion() {
        return true;
    }

    @Override
    public String getNombre() {
        return "ACTIVO";
    }
}
