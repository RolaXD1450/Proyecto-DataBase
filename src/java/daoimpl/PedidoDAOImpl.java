package daoimpl;

import dao.PedidoDAO;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import model.Pedido;
import singleton.ConexionBD;

public class PedidoDAOImpl implements PedidoDAO {

    private Connection con;

    public PedidoDAOImpl() {
        con = ConexionBD.getInstancia().getConexion();
    }

    public PedidoDAOImpl(Connection con) {
        this.con = con;
    }

    private Pedido mapear(ResultSet rs) throws Exception {

        Pedido p = new Pedido();

        p.setIdPedido(rs.getInt("idPedido"));
        p.setFechaPedido(rs.getTimestamp("fechaPedido"));
        p.setTotal(rs.getDouble("total"));
        p.setIdUsuario(rs.getInt("idUsuario"));
        p.setIdDireccionUsuario(rs.getInt("idDireccionUsuario"));
        p.setIdRestaurante(rs.getInt("idRestaurante"));
        p.setIdEstadoPedido(rs.getInt("idEstadoPedido"));

        int idRepartidor = rs.getInt("idUsuarioRepartidor");
        p.setIdUsuarioRepartidor(rs.wasNull() ? null : idRepartidor);

        try { p.setNombreEstado(rs.getString("nombreEstado")); } catch (Exception ignored) {}
        try { p.setNombreCliente(rs.getString("nombreCliente")); } catch (Exception ignored) {}
        try { p.setNombreRepartidor(rs.getString("nombreRepartidor")); } catch (Exception ignored) {}
        try { p.setDireccionEntrega(rs.getString("direccionEntrega")); } catch (Exception ignored) {}

        return p;

    }

    @Override
    public int registrar(Pedido pedido) {

        String sql = "INSERT INTO Pedido "
                + "(total, idUsuario, idDireccionUsuario, idRestaurante, idEstadoPedido, idUsuarioRepartidor) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setBigDecimal(1, BigDecimal.valueOf(pedido.getTotal()));
            ps.setInt(2, pedido.getIdUsuario());
            ps.setInt(3, pedido.getIdDireccionUsuario());
            ps.setInt(4, pedido.getIdRestaurante());
            ps.setInt(5, pedido.getIdEstadoPedido());

            if (pedido.getIdUsuarioRepartidor() == null) {
                ps.setNull(6, java.sql.Types.INTEGER);
            } else {
                ps.setInt(6, pedido.getIdUsuarioRepartidor());
            }

            int filas = ps.executeUpdate();

            if (filas == 0) {
                return 0;
            }

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0;

    }

    @Override
    public Pedido obtenerPorId(int idPedido) {

        String sql = "SELECT p.*, e.nombre AS nombreEstado, "
                + "(u.nombres || ' ' || u.apellidos) AS nombreCliente, "
                + "(r.nombres || ' ' || r.apellidos) AS nombreRepartidor, "
                + "d.direccion AS direccionEntrega "
                + "FROM Pedido p "
                + "LEFT JOIN EstadoPedido e ON p.idEstadoPedido = e.idEstadoPedido "
                + "LEFT JOIN Usuario u ON p.idUsuario = u.idUsuario "
                + "LEFT JOIN Usuario r ON p.idUsuarioRepartidor = r.idUsuario "
                + "LEFT JOIN DireccionUsuario d ON p.idDireccionUsuario = d.idDireccionUsuario "
                + "WHERE p.idPedido = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idPedido);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapear(rs);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;

    }

    @Override
    public List<Pedido> listarPorUsuario(int idUsuario) {

        List<Pedido> lista = new ArrayList<>();

        String sql = "SELECT p.*, e.nombre AS nombreEstado, "
                + "(r.nombres || ' ' || r.apellidos) AS nombreRepartidor, "
                + "d.direccion AS direccionEntrega "
                + "FROM Pedido p "
                + "LEFT JOIN EstadoPedido e ON p.idEstadoPedido = e.idEstadoPedido "
                + "LEFT JOIN Usuario r ON p.idUsuarioRepartidor = r.idUsuario "
                + "LEFT JOIN DireccionUsuario d ON p.idDireccionUsuario = d.idDireccionUsuario "
                + "WHERE p.idUsuario = ? ORDER BY p.idPedido DESC";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idUsuario);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapear(rs));
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;

    }

    @Override
    public List<Pedido> listarPorRepartidor(int idUsuarioRepartidor) {

        List<Pedido> lista = new ArrayList<>();

        String sql = "SELECT p.*, e.nombre AS nombreEstado, "
                + "(u.nombres || ' ' || u.apellidos) AS nombreCliente, "
                + "d.direccion AS direccionEntrega "
                + "FROM Pedido p "
                + "LEFT JOIN EstadoPedido e ON p.idEstadoPedido = e.idEstadoPedido "
                + "LEFT JOIN Usuario u ON p.idUsuario = u.idUsuario "
                + "LEFT JOIN DireccionUsuario d ON p.idDireccionUsuario = d.idDireccionUsuario "
                + "WHERE p.idUsuarioRepartidor = ? ORDER BY p.idPedido DESC";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idUsuarioRepartidor);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapear(rs));
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;

    }

    @Override
    public List<Pedido> listarSinAsignar() {

        List<Pedido> lista = new ArrayList<>();

        String sql = "SELECT p.*, e.nombre AS nombreEstado, "
                + "(u.nombres || ' ' || u.apellidos) AS nombreCliente, "
                + "d.direccion AS direccionEntrega "
                + "FROM Pedido p "
                + "LEFT JOIN EstadoPedido e ON p.idEstadoPedido = e.idEstadoPedido "
                + "LEFT JOIN Usuario u ON p.idUsuario = u.idUsuario "
                + "LEFT JOIN DireccionUsuario d ON p.idDireccionUsuario = d.idDireccionUsuario "
                + "WHERE p.idUsuarioRepartidor IS NULL AND p.idEstadoPedido NOT IN (6, 7) "
                + "ORDER BY p.idPedido";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapear(rs));
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;

    }

    @Override
    public List<Pedido> listarTodos() {

        List<Pedido> lista = new ArrayList<>();

        String sql = "SELECT p.*, e.nombre AS nombreEstado, "
                + "(u.nombres || ' ' || u.apellidos) AS nombreCliente, "
                + "(r.nombres || ' ' || r.apellidos) AS nombreRepartidor, "
                + "d.direccion AS direccionEntrega "
                + "FROM Pedido p "
                + "LEFT JOIN EstadoPedido e ON p.idEstadoPedido = e.idEstadoPedido "
                + "LEFT JOIN Usuario u ON p.idUsuario = u.idUsuario "
                + "LEFT JOIN Usuario r ON p.idUsuarioRepartidor = r.idUsuario "
                + "LEFT JOIN DireccionUsuario d ON p.idDireccionUsuario = d.idDireccionUsuario "
                + "ORDER BY p.idPedido DESC";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapear(rs));
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;

    }

    @Override
    public boolean actualizarEstado(int idPedido, int idEstadoPedido) {

        String sql = "UPDATE Pedido SET idEstadoPedido = ? WHERE idPedido = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idEstadoPedido);
            ps.setInt(2, idPedido);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;

    }

    @Override
    public boolean asignarRepartidor(int idPedido, int idUsuarioRepartidor) {

        String sql = "UPDATE Pedido SET idUsuarioRepartidor = ? WHERE idPedido = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idUsuarioRepartidor);
            ps.setInt(2, idPedido);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;

    }

    @Override
    public boolean autoasignar(int idPedido, int idUsuarioRepartidor) {

        // La condicion "idUsuarioRepartidor IS NULL" hace que la
        // asignacion sea atomica: si dos repartidores hacen clic casi
        // al mismo tiempo, solo el primer UPDATE afecta una fila; el
        // segundo no encuentra el pedido libre y no cambia nada.
        String sql = "UPDATE Pedido SET idUsuarioRepartidor = ? "
                + "WHERE idPedido = ? AND idUsuarioRepartidor IS NULL";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idUsuarioRepartidor);
            ps.setInt(2, idPedido);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;

    }
}
