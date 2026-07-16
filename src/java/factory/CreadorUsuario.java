package factory;

import model.TipoUsuario;
import model.Usuario;


public abstract class CreadorUsuario {

    public Usuario crearUsuario(String nombres, String apellidos, String correo,
            String password, String telefono) {

        Usuario usuario = new Usuario();

        usuario.setNombres(nombres);
        usuario.setApellidos(apellidos);
        usuario.setCorreo(correo);
        usuario.setPassword(password);
        usuario.setTelefono(telefono);
        usuario.setTipoUsuario(obtenerTipoUsuario());
        usuario.setEstado("ACTIVO");
        usuario.setIntentosFallidos(0);

        return usuario;

    }

    protected abstract TipoUsuario obtenerTipoUsuario();

}
