
package dao;

import conexion.ConexionBD;
import modelo.Usuario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class UsuarioDAO {

    // 1. REGISTRAR USUARIO Y RECUPERAR SU ID
    public int insertar(Usuario usuario) {

        String sql = "INSERT INTO usuarios "
                + "(nombre, correo, contrasena, puntos) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection conexion = ConexionBD.conectar()) {

            if (conexion == null) {
                return -1;
            }

            try (PreparedStatement consulta = conexion.prepareStatement(
                    sql, Statement.RETURN_GENERATED_KEYS)) {

                consulta.setString(1, usuario.getNombre());
                consulta.setString(2, usuario.getCorreo());
                consulta.setString(3, usuario.getContrasena());
                consulta.setInt(4, usuario.getPuntos());

                int filas = consulta.executeUpdate();

                if (filas > 0) {

                    try (ResultSet claves = consulta.getGeneratedKeys()) {

                        if (claves.next()) {

                            int idGenerado = claves.getInt(1);

                            usuario.setIdUsuario(idGenerado);

                            System.out.println(
                                "Usuario registrado correctamente."
                            );

                            System.out.println(
                                "ID generado: " + idGenerado
                            );

                            return idGenerado;
                        }
                    }
                }

            }

        } catch (SQLException e) {
            System.out.println("Error al registrar: " + e.getMessage());
        }

        return -1;
    }

    // 2. CONSULTAR USUARIOS
    public void consultar() {

        String sql = "SELECT * FROM usuarios";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement consulta = conexion.prepareStatement(sql);
             ResultSet resultado = consulta.executeQuery()) {

            while (resultado.next()) {

                System.out.println("ID: " + resultado.getInt("id_usuario"));
                System.out.println("Nombre: " + resultado.getString("nombre"));
                System.out.println("Correo: " + resultado.getString("correo"));
                System.out.println("Puntos: " + resultado.getInt("puntos"));

                System.out.println("------------------------");
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar: " + e.getMessage());
        }
    }

    // 3. ACTUALIZAR USUARIO
    public boolean actualizar(Usuario usuario) {

        String sql = "UPDATE usuarios SET nombre = ?, "
                + "correo = ?, contrasena = ?, puntos = ? "
                + "WHERE id_usuario = ?";

        try (Connection conexion = ConexionBD.conectar()) {

            if (conexion == null) {
                return false;
            }

            try (PreparedStatement consulta = conexion.prepareStatement(sql)) {

                consulta.setString(1, usuario.getNombre());
                consulta.setString(2, usuario.getCorreo());
                consulta.setString(3, usuario.getContrasena());
                consulta.setInt(4, usuario.getPuntos());
                consulta.setInt(5, usuario.getIdUsuario());

                int filas = consulta.executeUpdate();

                System.out.println("Usuarios actualizados: " + filas);

                return filas > 0;
            }

        } catch (SQLException e) {
            System.out.println("Error al actualizar: " + e.getMessage());
            return false;
        }
    }

    // 4. ELIMINAR USUARIO
    public boolean eliminar(int idUsuario) {

        String sql = "DELETE FROM usuarios WHERE id_usuario = ?";

        try (Connection conexion = ConexionBD.conectar()) {

            if (conexion == null) {
                return false;
            }

            try (PreparedStatement consulta = conexion.prepareStatement(sql)) {

                consulta.setInt(1, idUsuario);

                int filas = consulta.executeUpdate();

                System.out.println("Usuarios eliminados: " + filas);

                return filas > 0;
            }

        } catch (SQLException e) {
            System.out.println("Error al eliminar: " + e.getMessage());
            return false;
        }
    }
}
