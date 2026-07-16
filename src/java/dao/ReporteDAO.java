package dao;

import java.util.List;
import model.ProductoVendido;

public interface ReporteDAO {

    double totalVentas();

    int totalPedidos();

    int totalUsuarios();

    List<ProductoVendido> productosMasVendidos(int limite);

    java.util.Map<String, Integer> pedidosPorEstado();

}
