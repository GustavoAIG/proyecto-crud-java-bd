import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class UsuarioDAO {

    public void insertarUsuario(String nombre, int edad) {

        String sql = "INSERT INTO usuarios (nombre, edad) VALUES (?, ?)";

        try (Connection conn = Conexion.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nombre);
            stmt.setInt(2, edad);

            stmt.executeUpdate();

            System.out.println("Usuario insertado correctamente ✅");
        } catch (SQLException e) {
            System.out.println("Error al insertar: " + e.getMessage());
        }
    }

    public ArrayList<Usuario> listarUsuarios() {

        ArrayList<Usuario> lista = new ArrayList<>();

        String sql = "SELECT * FROM usuarios";

        try (Connection conn = Conexion.conectar();
        PreparedStatement stmt = conn.prepareStatement(sql);
        ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Usuario u = new Usuario(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getInt("edad")
                );
                lista.add(u);
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        return lista;
    }

    public String buscarPorId(int idBuscado) {

        String sql = "SELECT * FROM usuarios WHERE id = ?";
        String resultado = "Usuario no encontrado";

        try (Connection conn = Conexion.conectar();
        PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idBuscado);

            var rs = stmt.executeQuery();

            if (rs.next()) {
                int id = rs.getInt("id");
                String nombre = rs.getString("nombre");
                int edad = rs.getInt("edad");

                resultado = id + " - " + nombre + " - " + edad;

            }
        } catch (SQLException e) {
            System.out.println("Error al buscar: " + e.getMessage());
        }

        return resultado;

    }

    public void actualizarUsuario(int id, String nuevoNombre, int nuevaEdad) {

        String sql = "UPDATE usuarios SET nombre = ?, edad = ? WHERE id = ?";

        try (Connection conn = Conexion.conectar();
        PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nuevoNombre);
            stmt.setInt(2, nuevaEdad);
            stmt.setInt(3, id);

            int filas = stmt.executeUpdate();

            if (filas > 0) {
                System.out.println("Usuario actualizado ✅");
            } else {
                System.out.println("Usuario no encontrado ❌");
            }
        } catch (Exception e) {
            System.out.println("Error al actualizar: " + e.getMessage());
        }
    }

    public void eliminarUsuario(int id) {

        String sql = "DELETE FROM usuarios WHERE id = ?";

        try (Connection conn = Conexion.conectar();
        PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            int filas = stmt.executeUpdate();

            if (filas > 0) {
                System.out.println("Usuario eliminado ✅");
            } else {
                System.out.println("Usuario no encontrado ❌");
            }
        } catch (SQLException e) {
            System.out.println("Error al eliminar: " + e.getMessage());
        }
    }
}
