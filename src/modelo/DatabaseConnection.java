package modelo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Clase responsable de gestionar la conexión a la base de datos.
 * Actúa como punto único de acceso (similar a un Singleton),
 * pero devuelve una nueva Connection en cada llamada.
 */
public class DatabaseConnection {
    
    private static final String URL = "jdbc:postgresql://localhost:5432/postgres";
    private static final String USER = "postgres";
    private static final String PASSWORD = "andree2020";

    // Constructor privado para que no se instancie desde fuera
    private DatabaseConnection() {
    }

    public static Connection connect() {
        return getConnection();
    }

    public static Connection getConnection() {
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Conexión establecida.");
        } catch (SQLException e) {
            System.out.println("Error al conectar a la base de datos.");
            e.printStackTrace();
        }
        return conn;
    }
}