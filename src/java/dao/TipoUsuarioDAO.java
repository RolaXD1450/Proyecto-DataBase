package dao;

import java.util.List;
import model.TipoUsuario;

public interface TipoUsuarioDAO {

    List<TipoUsuario> listar();

    TipoUsuario buscarPorId(int idTipoUsuario);

}