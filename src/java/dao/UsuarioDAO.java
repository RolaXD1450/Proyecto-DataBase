package dao;

import java.util.List;
import model.Usuario;

public interface UsuarioDAO {

    boolean registrar(Usuario usuario);

    boolean actualizar(Usuario usuario);

    boolean eliminar(int idUsuario);

    Usuario buscarPorId(int idUsuario);

    Usuario buscarPorCorreo(String correo);

    List<Usuario> listar();

    List<Usuario> listarPorTipo(int idTipoUsuario);

    boolean incrementarIntentosFallidos(int idUsuario);

    boolean resetearIntentosFallidos(int idUsuario);

    boolean actualizarEstado(int idUsuario, String estado);

    boolean actualizarPassword(int idUsuario, String passwordHash);

    int contarUsuarios();

}
