package daoimpl;

import dao.RestauranteDAO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import model.Restaurante;
import singleton.ConexionBD;

public class RestauranteDAOImpl implements RestauranteDAO {

    private Connection con;

    public RestauranteDAOImpl() {
        con = ConexionBD.getInstancia().getConexion();
    }

    @Override
    public List<Restaurante> listarTodos() {

        List<Restaurante> lista = new ArrayList<>();

        String sql = "SELECT idRestaurante, nombre, descripcion, direccion, telefono, "
                + "horaApertura, horaCierre, calificacion, tiempoEntregaPromedio "
                + "FROM Restaurante ORDER BY nombre";

        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Restaurante r = new Restaurante();
                r.setIdRestaurante(rs.getInt("idRestaurante"));
                r.setNombre(rs.getString("nombre"));
                r.setDescripcion(rs.getString("descripcion"));
                r.setDireccion(rs.getString("direccion"));
                r.setTelefono(rs.getString("telefono"));
                r.setHoraApertura(String.valueOf(rs.getTime("horaApertura")));
                r.setHoraCierre(String.valueOf(rs.getTime("horaCierre")));
                r.setCalificacion(rs.getDouble("calificacion"));
                r.setTiempoEntregaPromedio(rs.getInt("tiempoEntregaPromedio"));
                lista.add(r);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;

    }

    @Override
    public int registrar(Restaurante restaurante) {

        String sql = "INSERT INTO Restaurante "
                + "(nombre, descripcion, direccion, telefono, horaApertura, horaCierre, "
                + "calificacion, tiempoEntregaPromedio) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, restaurante.getNombre());
            ps.setString(2, restaurante.getDescripcion());
            ps.setString(3, restaurante.getDireccion());
            ps.setString(4, restaurante.getTelefono());
            ps.setTime(5, java.sql.Time.valueOf(restaurante.getHoraApertura() + ":00"));
            ps.setTime(6, java.sql.Time.valueOf(restaurante.getHoraCierre() + ":00"));
            ps.setDouble(7, restaurante.getCalificacion());
            ps.setInt(8, restaurante.getTiempoEntregaPromedio());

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
            System.out.println("[YaGo] ERROR al guardar Restaurante (nombre="
                    + restaurante.getNombre() + "): " + e.getMessage());
            e.printStackTrace();
        }

        return 0;

    }

}
