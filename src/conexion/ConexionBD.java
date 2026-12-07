
package conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

    private static final String URL =
        "jdbc:mysql://localhost:3306/xuantix_rewards";

    private static final String USUARIO = "root";

    public static Connection conectar() {

        String contrasena = System.getenv("XUANTIX_DB_PASSWORD");

        if (contrasena == null || contrasena.isEmpty()) {
            System.out.println("No se encontro la contraseña de MySQL.");
            return null;
        }

        try {
            Connection conexion = DriverManager.getConnection(
                URL, USUARIO, contrasena
            );

            System.out.println("Conexion exitosa con Xuantix Rewards.");

            return conexion;

        } catch (SQLException e) {

            System.out.println("Error al conectar con la base de datos.");
            System.out.println(e.getMessage());

            return null;
        }
    }
}
