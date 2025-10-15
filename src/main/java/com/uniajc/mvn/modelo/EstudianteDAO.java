package com.uniajc.mvn.modelo;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EstudianteDAO {

    // Guardar un nuevo estudiante en la base de datos
    public void guardar(Estudiante estudiante) {
        String sql = "INSERT INTO estudiante (nombre, edad) VALUES (?, ?)";
        try (Connection conn = ConexionDatabase.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, estudiante.getNombre());
            stmt.setInt(2, estudiante.getEdad());
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al guardar estudiante: " + e.getMessage());
        }
    }

    // Eliminar un estudiante de la base de datos
    public void eliminar(Estudiante estudiante) {
        String sql = "DELETE FROM estudiante WHERE nombre = ? AND edad = ?";
        try (Connection conn = ConexionDatabase.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, estudiante.getNombre());
            stmt.setInt(2, estudiante.getEdad());
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al eliminar estudiante: " + e.getMessage());
        }
    }

    // Listar todos los estudiantes desde la base de datos
    public List<Estudiante> listar() {
        List<Estudiante> estudiantes = new ArrayList<>();
        String sql = "SELECT * FROM estudiante";
        try (Connection conn = ConexionDatabase.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                String nombre = rs.getString("nombre");
                int edad = rs.getInt("edad");
                estudiantes.add(new Estudiante(nombre, edad));
            }

        } catch (SQLException e) {
            System.out.println("Error al listar estudiantes: " + e.getMessage());
        }
        return estudiantes;
    }
}