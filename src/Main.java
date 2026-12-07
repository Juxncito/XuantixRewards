
import dao.UsuarioDAO;
import modelo.Usuario;

public class Main {

    public static void main(String[] args) {

        UsuarioDAO usuarioDAO = new UsuarioDAO();

        // 1. REGISTRAR USUARIO
        System.out.println("=== REGISTRAR USUARIO ===");

        Usuario nuevoUsuario = new Usuario(
            0,
            "Carlos Ramirez",
            "carlos.prueba@xuantix.com",
            "claveTemporal123",
            100
        );

        int idGenerado = usuarioDAO.insertar(nuevoUsuario);

        // Continuar solo si el registro fue exitoso
        if (idGenerado == -1) {
            System.out.println("No se pudo registrar el usuario.");
            return;
        }

        // 2. CONSULTAR USUARIOS
        System.out.println("\n=== CONSULTAR USUARIOS ===");

        usuarioDAO.consultar();

        // 3. ACTUALIZAR USUARIO
        System.out.println("\n=== ACTUALIZAR USUARIO ===");

        Usuario usuarioActualizado = new Usuario(
            idGenerado,
            "Carlos Ramirez",
            nuevoUsuario.getCorreo(),
            "claveTemporal456",
            500
        );

        usuarioDAO.actualizar(usuarioActualizado);

        // 4. ELIMINAR USUARIO
        System.out.println("\n=== ELIMINAR USUARIO ===");

        usuarioDAO.eliminar(idGenerado);

        // 5. CONSULTA FINAL
        System.out.println("\n=== LISTADO FINAL ===");

        usuarioDAO.consultar();
    }
}
