package state;

public class CuentaBloqueada implements EstadoCuenta {

    @Override
    public boolean puedeIniciarSesion() {
        return false;
    }

    @Override
    public String getNombre() {
        return "BLOQUEADO";
    }
}
