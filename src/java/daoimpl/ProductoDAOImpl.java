package daoimpl;

import dao.ProductoDAO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import model.Producto;
import singleton.ConexionBD;

public class ProductoDAOImpl implements ProductoDAO {

    private Connection con;

    public ProductoDAOImpl() {

        con = ConexionBD.getInstancia().getConexion();

    }

    private Producto mapear(ResultSet rs) throws Exception {

        Producto p = new Producto();

        p.setIdProducto(rs.getInt("idProducto"));
        p.setNombre(rs.getString("nombre"));
        p.setDescripcion(rs.getString("descripcion"));
        p.setPrecio(rs.getDouble("precio"));
        p.setIdCategoria(rs.getInt("idCategoria"));
        p.setIdRestaurante(rs.getInt("idRestaurante"));
        p.setImagen(rs.getString("imagen"));
        p.setNombreRestaurante(rs.getString("restaurante"));
        try { p.setNombreCategoria(rs.getString("categoria")); } catch (Exception ignored) {}
        p.setCalificacion(rs.getDouble("calificacion"));
        p.setTiempoEntregaPromedio(rs.getInt("tiempoEntregaPromedio"));

        return p;

    }

    @Override
    public List<Producto> listarProductos() {

        List<Producto> lista = new ArrayList<>();

        String sql =
        "SELECT p.*, " +
        "r.nombre AS restaurante, " +
        "r.calificacion, " +
        "r.tiempoEntregaPromedio, " +
        "c.nombre AS categoria " +
        "FROM Producto p " +
        "INNER JOIN Restaurante r " +
        "ON p.idRestaurante = r.idRestaurante " +
        "LEFT JOIN Categoria c " +
        "ON p.idCategoria = c.idCategoria " +
        "ORDER BY p.idProducto";

        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(mapear(rs));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;

    }

    @Override
    public List<Producto> buscarProductos(String texto) {

        List<Producto> lista = new ArrayList<>();

        String sql =
        "SELECT p.*, " +
        "r.nombre AS restaurante, " +
        "r.calificacion, " +
        "r.tiempoEntregaPromedio, " +
        "c.nombre AS categoria " +
        "FROM Producto p " +
        "INNER JOIN Restaurante r " +
        "ON p.idRestaurante = r.idRestaurante " +
        "LEFT JOIN Categoria c " +
        "ON p.idCategoria = c.idCategoria " +
        "WHERE LOWER(p.nombre) LIKE ? OR LOWER(r.nombre) LIKE ? OR LOWER(p.descripcion) LIKE ? " +
        "ORDER BY p.idProducto";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            String comodin = "%" + texto.toLowerCase() + "%";

            ps.setString(1, comodin);
            ps.setString(2, comodin);
            ps.setString(3, comodin);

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
    public Producto obtenerPorId(int idProducto) {

        Producto producto = null;

        String sql =
            "SELECT p.*, " +
            "r.nombre AS restaurante, " +
            "r.calificacion, " +
            "r.tiempoEntregaPromedio, " +
            "c.nombre AS categoria " +
            "FROM Producto p " +
            "INNER JOIN Restaurante r " +
            "ON p.idRestaurante = r.idRestaurante " +
            "LEFT JOIN Categoria c " +
            "ON p.idCategoria = c.idCategoria " +
            "WHERE p.idProducto = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idProducto);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    producto = mapear(rs);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return producto;

    }

    @Override
    public boolean registrar(Producto producto) {

        String sql = "INSERT INTO Producto (nombre, descripcion, precio, idCategoria, idRestaurante, imagen) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, producto.getNombre());
            ps.setString(2, producto.getDescripcion());
            ps.setDouble(3, producto.getPrecio());
            ps.setInt(4, producto.getIdCategoria());
            ps.setInt(5, producto.getIdRestaurante());
            ps.setString(6, producto.getImagen());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;

    }

    @Override
    public boolean actualizar(Producto producto) {

        String sql = "UPDATE Producto SET nombre = ?, descripcion = ?, precio = ?, "
                + "idCategoria = ?, idRestaurante = ?, imagen = ? WHERE idProducto = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, producto.getNombre());
            ps.setString(2, producto.getDescripcion());
            ps.setDouble(3, producto.getPrecio());
            ps.setInt(4, producto.getIdCategoria());
            ps.setInt(5, producto.getIdRestaurante());
            ps.setString(6, producto.getImagen());
            ps.setInt(7, producto.getIdProducto());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;

    }

    @Override
    public boolean eliminar(int idProducto) {

        String sql = "DELETE FROM Producto WHERE idProducto = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idProducto);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;

    }

}
