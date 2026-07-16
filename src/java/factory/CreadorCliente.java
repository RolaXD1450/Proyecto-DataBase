package factory;

import model.TipoUsuario;

public class CreadorCliente extends CreadorUsuario {

    @Override
    protected TipoUsuario obtenerTipoUsuario() {
        return new TipoUsuario(1, "Cliente");
    }
}
