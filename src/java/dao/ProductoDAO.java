package dao;

import java.util.List;
import model.Producto;

public interface ProductoDAO {

    List<Producto> listarProductos();

    List<Producto> buscarProductos(String texto);

    Producto obtenerPorId(int idProducto);

    boolean registrar(Producto producto);

    boolean actualizar(Producto producto);

    boolean eliminar(int idProducto);

}
