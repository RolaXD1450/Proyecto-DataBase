package singleton;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

    // Datos de conexión
    private static final String URL = "jdbc:postgresql://localhost:5432/YaGo";
    private static final String USUARIO = "postgres";
    private static final String PASSWORD = "root";

    // Instancia única del Singleton
    private static ConexionBD instancia;

    // Objeto de conexión
    private Connection conexion;

    // Constructor privado
    private ConexionBD() {

        try {

            Class.forName("org.postgresql.Driver");

            conexion = abrirConexion();

            System.out.println("Conexión exitosa a PostgreSQL.");

        } catch (ClassNotFoundException | SQLException e) {

            throw new RuntimeException("No se pudo conectar a la base de datos.", e);

        }

    }

    // Devuelve la única instancia del Singleton
    public static ConexionBD getInstancia() {

        if (instancia == null) {
            instancia = new ConexionBD();
        }

        return instancia;

    }

    // Devuelve la conexión
    public Connection getConexion() {

        return conexion;

    }

    /**
     * Abre una conexion independiente para operaciones transaccionales.
     */
    public static Connection abrirConexion() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, PASSWORD);
    }

}
