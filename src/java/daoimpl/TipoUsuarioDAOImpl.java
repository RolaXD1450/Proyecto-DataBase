
package daoimpl;

import dao.TipoUsuarioDAO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.TipoUsuario;
import singleton.ConexionBD;

public class TipoUsuarioDAOImpl implements TipoUsuarioDAO{

    private Connection conexion;

    public TipoUsuarioDAOImpl() {
    conexion = ConexionBD.getInstancia().getConexion();
    }
    
    @Override
    public List<TipoUsuario> listar() {

        List<TipoUsuario> lista = new ArrayList<>();

        String sql = "SELECT * FROM TipoUsuario ORDER BY idTipoUsuario";

        try {

            PreparedStatement ps = conexion.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                TipoUsuario tipo = new TipoUsuario();

                tipo.setIdTipoUsuario(rs.getInt("idTipoUsuario"));
                tipo.setNombre(rs.getString("nombre"));

                lista.add(tipo);
   
            }

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return lista;

    }

    @Override
    public TipoUsuario buscarPorId(int idTipoUsuario) {

        String sql = "SELECT * FROM TipoUsuario WHERE idTipoUsuario = ?";

        try {

            PreparedStatement ps = conexion.prepareStatement(sql);

            ps.setInt(1, idTipoUsuario);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                TipoUsuario tipo = new TipoUsuario();

                tipo.setIdTipoUsuario(rs.getInt("idTipoUsuario"));
                tipo.setNombre(rs.getString("nombre"));

                return tipo;

            }

        } catch (SQLException e) {

           e.printStackTrace();

        }

        return null;
    }

}