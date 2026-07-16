package factory;


public class FabricaUsuario {

    public static CreadorUsuario obtenerCreador(int idTipoUsuario) {

        switch (idTipoUsuario) {
            case 2: return new CreadorRepartidor();
            case 3: return new CreadorAdministrador();
            default: return new CreadorCliente();
        }

    }
}
