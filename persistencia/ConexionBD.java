package persistencia;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {
    private static final String URL = "jdbc:mysql://localhost:3306/cafeteria_db";
    private static final String USUARIO = "root";
    private static final String PASSWORD = "";

    public static String conectar() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection conexion = DriverManager.getConnection(URL, USUARIO, PASSWORD)) {
                return "JDBC: Conexión exitosa a la base de datos.";
            }
        } catch (ClassNotFoundException e) {
            return "JDBC Aviso: Driver no encontrado. Modo local activo.";
        } catch (SQLException e) {
            return "JDBC Aviso: Sin servidor BD. Modo local activo.";
        }
    }
}