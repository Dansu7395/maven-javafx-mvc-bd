package com.uniajc.mvn.modelo;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CursoDAO {

    public void guardar(Curso curso) {
        String sql = "INSERT INTO curso (nombre, codigo) VALUES (?, ?)";
        try (Connection conn = ConexionDatabase.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, curso.getNombre());
            stmt.setInt(2, curso.getCodigo());
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al guardar curso: " + e.getMessage());
        }
    }

    public void eliminar(Curso curso) {
        String sql = "DELETE FROM curso WHERE codigo = ?";
        try (Connection conn = ConexionDatabase.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, curso.getCodigo());
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al eliminar curso: " + e.getMessage());
        }
    }

    public List<Curso> listar() {
        List<Curso> cursos = new ArrayList<>();
        String sql = "SELECT * FROM curso";
        try (Connection conn = ConexionDatabase.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                String nombre = rs.getString("nombre");
                int codigo = rs.getInt("codigo");
                cursos.add(new Curso(nombre, codigo));
            }

        } catch (SQLException e) {
            System.out.println("Error al listar cursos: " + e.getMessage());
        }
        return cursos;
    }
}
