package daoimpl;

import dao.ReporteDAO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import model.ProductoVendido;
import singleton.ConexionBD;

public class ReporteDAOImpl implements ReporteDAO {

    private Connection con;

    public ReporteDAOImpl() {
        con = ConexionBD.getInstancia().getConexion();
    }

    @Override
    public double totalVentas() {

        // Se calcula sobre Pedido (no sobre Pago) porque el pedido es
        // el registro fuente de verdad: siempre existe apenas se
        // confirma la compra, aunque el guardado del pago o del
        // detalle fallen por algun problema aparte. Se excluyen los
        // pedidos Cancelados (idEstadoPedido = 7, segun la tabla
        // EstadoPedido real: 1 Pendiente, 2 Confirmado, 3 Preparando,
        // 4 Listo para recoger, 5 En camino, 6 Entregado, 7 Cancelado).
        String sql = "SELECT COALESCE(SUM(total), 0) AS total FROM Pedido WHERE idEstadoPedido <> 7";

        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getDouble("total");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0;

    }

    @Override
    public int totalPedidos() {

        String sql = "SELECT COUNT(*) AS total FROM Pedido";

        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getInt("total");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0;

    }

    @Override
    public int totalUsuarios() {

        String sql = "SELECT COUNT(*) AS total FROM Usuario";

        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getInt("total");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0;

    }

    @Override
    public List<ProductoVendido> productosMasVendidos(int limite) {

        List<ProductoVendido> lista = new ArrayList<>();

        String sql = "SELECT pr.nombre AS nombre, SUM(dp.cantidad) AS cantidad "
                + "FROM DetallePedido dp "
                + "INNER JOIN Producto pr ON dp.idProducto = pr.idProducto "
                + "GROUP BY pr.nombre "
                + "ORDER BY cantidad DESC "
                + "LIMIT ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, limite);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    lista.add(new ProductoVendido(rs.getString("nombre"), rs.getInt("cantidad")));
                }

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;

    }

    @Override
    public Map<String, Integer> pedidosPorEstado() {

        Map<String, Integer> mapa = new LinkedHashMap<>();

        String sql = "SELECT e.nombre AS nombre, COUNT(p.idPedido) AS cantidad "
                + "FROM EstadoPedido e "
                + "LEFT JOIN Pedido p ON p.idEstadoPedido = e.idEstadoPedido "
                + "GROUP BY e.idEstadoPedido, e.nombre "
                + "ORDER BY e.idEstadoPedido";

        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                mapa.put(rs.getString("nombre"), rs.getInt("cantidad"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return mapa;

    }
}
