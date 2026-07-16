package daoimpl;

import dao.CategoriaDAO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import model.Categoria;
import singleton.ConexionBD;

public class CategoriaDAOImpl implements CategoriaDAO {

    private Connection con;

    public CategoriaDAOImpl() {
        con = ConexionBD.getInstancia().getConexion();
    }

    @Override
    public List<Categoria> listarTodas() {

        List<Categoria> lista = new ArrayList<>();

        String sql = "SELECT idCategoria, nombre FROM Categoria ORDER BY nombre";

        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(new Categoria(rs.getInt("idCategoria"), rs.getString("nombre")));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;

    }

}
