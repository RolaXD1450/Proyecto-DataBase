package state;

/**
 * Patrón State: representa el comportamiento de la cuenta de un Usuario
 * segun si puede o no iniciar sesion (ACTIVO / BLOQUEADO).
 */
public interface EstadoCuenta {

    boolean puedeIniciarSesion();

    String getNombre();

}
