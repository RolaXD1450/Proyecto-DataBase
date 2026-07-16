package dao;

import java.util.List;
import model.DireccionUsuario;

public interface DireccionUsuarioDAO {

    boolean registrar(DireccionUsuario direccion);

    List<DireccionUsuario> listarPorUsuario(int idUsuario);

    DireccionUsuario obtenerPorId(int idDireccionUsuario);

    boolean actualizar(DireccionUsuario direccion);

    boolean eliminar(int idDireccionUsuario);

}