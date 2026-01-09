package Main.Java.Contratos;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConexionBD {

    // Detalles de la conexión a la base de datos
    private static final String URL = "jdbc:mysql://localhost:3306/contratos_andalucia";
    private static final String USER = "root";
    private static final String PASS = "";

    // Método para obtener la conexión a la base de datos
    public static Connection getConexion() throws Exception {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}

