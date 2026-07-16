package factory;

import model.TipoUsuario;

public class CreadorAdministrador extends CreadorUsuario {

    @Override
    protected TipoUsuario obtenerTipoUsuario() {
        return new TipoUsuario(3, "Administrador");
    }
}
