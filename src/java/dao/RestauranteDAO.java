package dao;

import java.util.List;
import model.Restaurante;

public interface RestauranteDAO {

    List<Restaurante> listarTodos();

    int registrar(Restaurante restaurante);

}
