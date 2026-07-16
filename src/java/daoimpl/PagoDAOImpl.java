package daoimpl;

import dao.PagoDAO;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import model.Pago;
import singleton.ConexionBD;

public class PagoDAOImpl implements PagoDAO {

    private Connection con;

    public PagoDAOImpl() {
        con = ConexionBD.getInstancia().getConexion();
    }

    public PagoDAOImpl(Connection con) {
        this.con = con;
    }

    @Override
    public boolean registrar(Pago pago) {

        // Tu tabla Pago no tiene columna "estadoPago" (cada fila en
        // Pago ya representa, por diseño, un pago completado —
        // idPedido incluso es UNIQUE ahi). Por eso no se envia esa
        // columna en el INSERT.
        String sql = "INSERT INTO Pago (idPedido, idMetodoPago, monto) "
                + "VALUES (?, ?, ?)";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, pago.getIdPedido());
            ps.setInt(2, pago.getIdMetodoPago());
            ps.setBigDecimal(3, BigDecimal.valueOf(pago.getMonto()));

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("[YaGo] ERROR al guardar Pago (idPedido="
                    + pago.getIdPedido() + ", idMetodoPago=" + pago.getIdMetodoPago() + "): "
                    + e.getMessage());
            e.printStackTrace();
        }

        return false;

    }

    @Override
    public Pago obtenerPorPedido(int idPedido) {

        String sql = "SELECT pg.*, mp.nombre AS nombreMetodoPago "
                + "FROM Pago pg "
                + "INNER JOIN MetodoPago mp ON pg.idMetodoPago = mp.idMetodoPago "
                + "WHERE pg.idPedido = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idPedido);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    Pago pago = new Pago();

                    pago.setIdPago(rs.getInt("idPago"));
                    pago.setIdPedido(rs.getInt("idPedido"));
                    pago.setIdMetodoPago(rs.getInt("idMetodoPago"));
                    pago.setNombreMetodoPago(rs.getString("nombreMetodoPago"));
                    pago.setMonto(rs.getDouble("monto"));
                    pago.setFechaPago(rs.getTimestamp("fechaPago"));
                    pago.setEstadoPago("COMPLETADO"); // la tabla no guarda este dato; todo pago registrado se asume completado

                    return pago;

                }

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;

    }

    @Override
    public double totalVentas() {

        String sql = "SELECT COALESCE(SUM(monto), 0) AS total FROM Pago";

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
}
