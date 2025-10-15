package com.uniajc.mvn.modelo;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProfesorDAO {

    // Guardar un nuevo profesor en la base de datos
    public void guardar(Profesor profesor) {
        String sql = "INSERT INTO profesor (nombre, asignatura) VALUES (?, ?)";
        try (Connection conn = ConexionDatabase.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, profesor.getNombre());
            stmt.setString(2, profesor.getAsignatura());
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al guardar profesor: " + e.getMessage());
        }
    }

    // Eliminar un profesor de la base de datos
    public void eliminar(Profesor profesor) {
        String sql = "DELETE FROM profesor WHERE nombre = ? AND asignatura = ?";
        try (Connection conn = ConexionDatabase.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, profesor.getNombre());
            stmt.setString(2, profesor.getAsignatura());
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al eliminar profesor: " + e.getMessage());
        }
    }

    // Listar todos los profesores desde la base de datos
    public List<Profesor> listar() {
        List<Profesor> profesores = new ArrayList<>();
        String sql = "SELECT * FROM profesor";
        try (Connection conn = ConexionDatabase.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                String nombre = rs.getString("nombre");
                String asignatura = rs.getString("asignatura");
                profesores.add(new Profesor(nombre, asignatura));
            }

        } catch (SQLException e) {
            System.out.println("Error al listar profesores: " + e.getMessage());
        }
        return profesores;
    }
}