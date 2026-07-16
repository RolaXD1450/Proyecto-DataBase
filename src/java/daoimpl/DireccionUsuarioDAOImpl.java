package daoimpl;

import dao.DireccionUsuarioDAO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import model.DireccionUsuario;
import singleton.ConexionBD;

public class DireccionUsuarioDAOImpl implements DireccionUsuarioDAO {

    private Connection con;

    public DireccionUsuarioDAOImpl() {

        con = ConexionBD.getInstancia().getConexion();

    }

    @Override
    public boolean registrar(DireccionUsuario direccion) {

    String sql =
    "INSERT INTO DireccionUsuario " +
    "(idUsuario, tipoDireccion, direccion, referencia, instrucciones) " +
    "VALUES (?, ?, ?, ?, ?)";

    try (PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, direccion.getIdUsuario());
        ps.setString(2, direccion.getTipoDireccion());
        ps.setString(3, direccion.getDireccion());
        ps.setString(4, direccion.getReferencia());
        ps.setString(5, direccion.getInstrucciones());

        return ps.executeUpdate() > 0;

    } catch (Exception e) {

        e.printStackTrace();

    }

    return false;

}

    @Override
    public List<DireccionUsuario> listarPorUsuario(int idUsuario) {

        List<DireccionUsuario> lista = new ArrayList<>();

        String sql =
        "SELECT * FROM DireccionUsuario " +
        "WHERE idUsuario = ? " +
        "ORDER BY idDireccionUsuario DESC";

        try {

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, idUsuario);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                DireccionUsuario d = new DireccionUsuario();

                d.setIdDireccionUsuario(rs.getInt("idDireccionUsuario"));
                d.setIdUsuario(rs.getInt("idUsuario"));
                d.setTipoDireccion(rs.getString("tipoDireccion"));
                d.setDireccion(rs.getString("direccion"));
                d.setReferencia(rs.getString("referencia"));
                d.setInstrucciones(rs.getString("instrucciones"));
                d.setFechaRegistro(rs.getTimestamp("fechaRegistro"));

                lista.add(d);

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return lista;

    }

    @Override
    public DireccionUsuario obtenerPorId(int idDireccionUsuario) {

        String sql = "SELECT * FROM DireccionUsuario WHERE idDireccionUsuario = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idDireccionUsuario);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    DireccionUsuario direccion = new DireccionUsuario();
                    direccion.setIdDireccionUsuario(rs.getInt("idDireccionUsuario"));
                    direccion.setIdUsuario(rs.getInt("idUsuario"));
                    direccion.setTipoDireccion(rs.getString("tipoDireccion"));
                    direccion.setDireccion(rs.getString("direccion"));
                    direccion.setReferencia(rs.getString("referencia"));
                    direccion.setInstrucciones(rs.getString("instrucciones"));
                    direccion.setFechaRegistro(rs.getTimestamp("fechaRegistro"));
                    return direccion;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;

    }

    @Override
    public boolean actualizar(DireccionUsuario direccion) {

        return false;

    }

    @Override
    public boolean eliminar(int idDireccionUsuario) {

        return false;

    }

}
