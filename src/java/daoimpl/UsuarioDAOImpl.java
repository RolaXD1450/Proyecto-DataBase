package daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.List;
import java.util.ArrayList;

import dao.UsuarioDAO;
import model.Usuario;
import model.TipoUsuario;
import singleton.ConexionBD;


public class UsuarioDAOImpl implements UsuarioDAO {

    private Connection conexion;

    public UsuarioDAOImpl() {
        conexion = ConexionBD.getInstancia().getConexion();
    }

    private Usuario mapear(ResultSet rs) throws SQLException {

        Usuario usuario = new Usuario();

        usuario.setIdUsuario(rs.getInt("idUsuario"));
        usuario.setNombres(rs.getString("nombres"));
        usuario.setApellidos(rs.getString("apellidos"));
        usuario.setCorreo(rs.getString("correo"));
        usuario.setPassword(rs.getString("password"));
        usuario.setTelefono(rs.getString("telefono"));
        usuario.setEstado(rs.getString("estado") == null ? "ACTIVO" : rs.getString("estado"));
        usuario.setIntentosFallidos(rs.getInt("intentosFallidos"));

        TipoUsuario tipo = new TipoUsuario();
        tipo.setIdTipoUsuario(rs.getInt("idTipoUsuario"));

        try {
            tipo.setNombre(rs.getString("nombreTipoUsuario"));
        } catch (SQLException ignored) {
        }

        usuario.setTipoUsuario(tipo);

        return usuario;

    }

    @Override
    public boolean registrar(Usuario usuario) {
        String sql = "INSERT INTO Usuario "
                + "(nombres, apellidos, correo, password, telefono, idTipoUsuario, estado, intentosFallidos) "
                + "VALUES (?, ?, ?, ?, ?, ?, 'ACTIVO', 0)";

        try (PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, usuario.getNombres());
            ps.setString(2, usuario.getApellidos());
            ps.setString(3, usuario.getCorreo());
            ps.setString(4, usuario.getPassword());
            ps.setString(5, usuario.getTelefono());
            ps.setInt(6, usuario.getTipoUsuario().getIdTipoUsuario());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("[YaGo] ERROR al crear Usuario (correo=" + usuario.getCorreo() + "): " + e.getMessage());
            e.printStackTrace();
        }

        return false;

    }

    @Override
    public boolean actualizar(Usuario usuario) {

       String sql = "UPDATE Usuario SET nombres = ?, apellidos = ?, correo = ?, "
               + "password = ?, telefono = ?, idTipoUsuario = ? WHERE idUsuario = ?";

       try (PreparedStatement ps = conexion.prepareStatement(sql)) {

           ps.setString(1, usuario.getNombres());
           ps.setString(2, usuario.getApellidos());
           ps.setString(3, usuario.getCorreo());
           ps.setString(4, usuario.getPassword());
           ps.setString(5, usuario.getTelefono());
           ps.setInt(6, usuario.getTipoUsuario().getIdTipoUsuario());
           ps.setInt(7, usuario.getIdUsuario());

          return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;

    }

    @Override
    public boolean eliminar(int idUsuario) {

        String sql = "DELETE FROM Usuario WHERE idUsuario = ?";

        try (PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, idUsuario);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;

    }

    @Override
    public Usuario buscarPorId(int idUsuario) {

        String sql = "SELECT u.*, t.nombre AS nombreTipoUsuario FROM Usuario u "
                + "INNER JOIN TipoUsuario t ON u.idTipoUsuario = t.idTipoUsuario "
                + "WHERE u.idUsuario = ?";

        try (PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, idUsuario);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapear(rs);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;

    }

    @Override
    public Usuario buscarPorCorreo(String correo) {

        String sql = "SELECT u.*, t.nombre AS nombreTipoUsuario FROM Usuario u "
                + "INNER JOIN TipoUsuario t ON u.idTipoUsuario = t.idTipoUsuario "
                + "WHERE u.correo = ?";

        try (PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, correo);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapear(rs);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;

    }

    @Override
    public List<Usuario> listar() {

        List<Usuario> lista = new ArrayList<>();

        String sql = "SELECT u.*, t.nombre AS nombreTipoUsuario FROM Usuario u "
                + "INNER JOIN TipoUsuario t ON u.idTipoUsuario = t.idTipoUsuario "
                + "ORDER BY u.idUsuario";

        try (PreparedStatement ps = conexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(mapear(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;

    }

    @Override
    public List<Usuario> listarPorTipo(int idTipoUsuario) {

        List<Usuario> lista = new ArrayList<>();

        String sql = "SELECT u.*, t.nombre AS nombreTipoUsuario FROM Usuario u "
                + "INNER JOIN TipoUsuario t ON u.idTipoUsuario = t.idTipoUsuario "
                + "WHERE u.idTipoUsuario = ? ORDER BY u.nombres";

        try (PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, idTipoUsuario);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapear(rs));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;

    }

    @Override
    public boolean incrementarIntentosFallidos(int idUsuario) {

        String sql = "UPDATE Usuario SET intentosFallidos = intentosFallidos + 1 WHERE idUsuario = ?";

        try (PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, idUsuario);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;

    }

    @Override
    public boolean resetearIntentosFallidos(int idUsuario) {

        String sql = "UPDATE Usuario SET intentosFallidos = 0 WHERE idUsuario = ?";

        try (PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, idUsuario);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;

    }

    @Override
    public boolean actualizarEstado(int idUsuario, String estado) {

        String sql = "UPDATE Usuario SET estado = ?, intentosFallidos = 0 WHERE idUsuario = ?";

        try (PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, estado);
            ps.setInt(2, idUsuario);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;

    }

    @Override
    public boolean actualizarPassword(int idUsuario, String passwordHash) {
        String sql = "UPDATE Usuario SET password = ? WHERE idUsuario = ?";

        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setString(1, passwordHash);
            ps.setInt(2, idUsuario);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    @Override
    public int contarUsuarios() {

        String sql = "SELECT COUNT(*) AS total FROM Usuario";

        try (PreparedStatement ps = conexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getInt("total");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return 0;

    }

}
