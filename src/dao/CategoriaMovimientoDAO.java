package dao;

import conexion.ConexionBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import modelo.CategoriaMovimiento;

public class CategoriaMovimientoDAO {

    // CREATE (Insertar)
    public boolean insertarCategoria(CategoriaMovimiento categoria) {
        String sql = "INSERT INTO categoria_movimiento (nombre, tipo, descripcion, estado) VALUES (?, ?, ?, ?)";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, categoria.getNombre());
            ps.setString(2, categoria.getTipo());
            ps.setString(3, categoria.getDescripcion());
            ps.setString(4, categoria.getEstado());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al insertar categoría: " + e.getMessage());
            return false;
        }
    }

    // READ (Consultar todos)
    public List<CategoriaMovimiento> listarCategorias() {
        List<CategoriaMovimiento> lista = new ArrayList<>();
        String sql = "SELECT id_categoria, nombre, tipo, descripcion, estado FROM categoria_movimiento";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                CategoriaMovimiento cat = new CategoriaMovimiento(
                        rs.getInt("id_categoria"),
                        rs.getString("nombre"),
                        rs.getString("tipo"),
                        rs.getString("descripcion"),
                        rs.getString("estado")
                );
                lista.add(cat);
            }
        } catch (SQLException e) {
            System.err.println("Error al consultar categorías: " + e.getMessage());
        }
        return lista;
    }

    // UPDATE (Actualizar por id_categoria)
    public boolean actualizarCategoria(CategoriaMovimiento categoria) {
        String sql = "UPDATE categoria_movimiento SET nombre = ?, tipo = ?, descripcion = ?, estado = ? WHERE id_categoria = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, categoria.getNombre());
            ps.setString(2, categoria.getTipo());
            ps.setString(3, categoria.getDescripcion());
            ps.setString(4, categoria.getEstado());
            ps.setInt(5, categoria.getIdCategoria());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al actualizar categoría: " + e.getMessage());
            return false;
        }
    }

    // DELETE (Eliminar por id_categoria)
    public boolean eliminarCategoria(int idCategoria) {
        String sql = "DELETE FROM categoria_movimiento WHERE id_categoria = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idCategoria);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al eliminar categoría: " + e.getMessage());
            return false;
        }
    }
}