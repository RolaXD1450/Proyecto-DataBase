package daoimpl;

import dao.DetallePedidoDAO;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import model.DetallePedido;
import singleton.ConexionBD;

public class DetallePedidoDAOImpl implements DetallePedidoDAO {

    private Connection con;

    public DetallePedidoDAOImpl() {
        con = ConexionBD.getInstancia().getConexion();
    }

    public DetallePedidoDAOImpl(Connection con) {
        this.con = con;
    }

    @Override
    public boolean registrar(DetallePedido detalle) {

        // Tu tabla DetallePedido tiene la columna "subtotal" como
        // NOT NULL y sin valor por defecto, asi que hay que enviarla
        // siempre. Se calcula como cantidad * precioUnitario (mismo
        // calculo que ya hace DetallePedido.getSubtotal()).
        String sql = "INSERT INTO DetallePedido (idPedido, idProducto, cantidad, precioUnitario, subtotal) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, detalle.getIdPedido());
            ps.setInt(2, detalle.getIdProducto());
            ps.setInt(3, detalle.getCantidad());
            ps.setBigDecimal(4, BigDecimal.valueOf(detalle.getPrecioUnitario()));
            ps.setBigDecimal(5, BigDecimal.valueOf(detalle.getSubtotal()));

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("[YaGo] ERROR al guardar DetallePedido (idPedido="
                    + detalle.getIdPedido() + ", idProducto=" + detalle.getIdProducto() + "): "
                    + e.getMessage());
            e.printStackTrace();
        }

        return false;

    }

    @Override
    public List<DetallePedido> listarPorPedido(int idPedido) {

        List<DetallePedido> lista = new ArrayList<>();

        String sql = "SELECT dp.*, pr.nombre AS nombreProducto, pr.imagen AS imagenProducto "
                + "FROM DetallePedido dp "
                + "INNER JOIN Producto pr ON dp.idProducto = pr.idProducto "
                + "WHERE dp.idPedido = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idPedido);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    DetallePedido d = new DetallePedido();

                    d.setIdDetallePedido(rs.getInt("idDetallePedido"));
                    d.setIdPedido(rs.getInt("idPedido"));
                    d.setIdProducto(rs.getInt("idProducto"));
                    d.setCantidad(rs.getInt("cantidad"));
                    d.setPrecioUnitario(rs.getDouble("precioUnitario"));
                    d.setNombreProducto(rs.getString("nombreProducto"));
                    d.setImagenProducto(rs.getString("imagenProducto"));

                    lista.add(d);

                }

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;

    }
}
