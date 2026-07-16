package factory;

import model.TipoUsuario;

public class CreadorRepartidor extends CreadorUsuario {

    @Override
    protected TipoUsuario obtenerTipoUsuario() {
        return new TipoUsuario(2, "Repartidor");
    }
}
