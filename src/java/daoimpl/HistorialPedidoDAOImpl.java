package daoimpl;

import dao.HistorialPedidoDAO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import memento.EstadoPedidoMemento;
import singleton.ConexionBD;

public class HistorialPedidoDAOImpl implements HistorialPedidoDAO {

    private Connection con;

    public HistorialPedidoDAOImpl() {
        con = ConexionBD.getInstancia().getConexion();
    }

    public HistorialPedidoDAOImpl(Connection con) {
        this.con = con;
    }

    @Override
    public boolean registrar(int idPedido, int idEstadoPedido, String nombreEstado) {

        String sql = "INSERT INTO HistorialPedido (idPedido, idEstadoPedido, nombreEstado) "
                + "VALUES (?, ?, ?)";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idPedido);
            ps.setInt(2, idEstadoPedido);
            ps.setString(3, nombreEstado);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;

    }

    @Override
    public List<EstadoPedidoMemento> listarPorPedido(int idPedido) {

        List<EstadoPedidoMemento> lista = new ArrayList<>();

        String sql = "SELECT * FROM HistorialPedido WHERE idPedido = ? ORDER BY idHistorial ASC";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idPedido);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    lista.add(new EstadoPedidoMemento(
                            rs.getInt("idPedido"),
                            rs.getInt("idEstadoPedido"),
                            rs.getString("nombreEstado"),
                            rs.getTimestamp("fecha")
                    ));

                }

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;

    }
}
