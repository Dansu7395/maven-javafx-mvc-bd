package com.uniajc.mvn.controlador;

import java.util.ArrayList;
import java.util.List;

import com.uniajc.mvn.modelo.Estudiante;
import com.uniajc.mvn.modelo.EstudianteDAO;
import com.uniajc.mvn.vista.VistaEstudianteFX;

public class ControladorEstudiante {
    private List<Estudiante> estudiantes;
    private VistaEstudianteFX vista;
    private EstudianteDAO estudianteDAO;

    // Constructor
    public ControladorEstudiante(VistaEstudianteFX vista) {
        this.vista = vista; // asignar la vista
        this.estudiantes = new ArrayList<>(); // lista en memoria
        this.estudianteDAO = new EstudianteDAO(); // inicializar DAO
        this.estudiantes.addAll(estudianteDAO.listar()); // cargar estudiantes desde la BD
    }

    // Actualizar la vista con los datos actuales
    public void actualizarVista() {
        if (vista != null) { // verificar que la vista no sea nula
            vista.mostrarDetallesEstudiante(estudiantes); // actualizar tabla
        }
    }

    // Agregar un nuevo estudiante
    public void agregarEstudiante(Estudiante estudiante) {
        this.estudiantes.add(estudiante); // agregar a la lista en memoria
        estudianteDAO.guardar(estudiante); // guardar también en Base de Datos
        actualizarVista(); // actualizar tabla
    }

    // Eliminar un estudiante
    public void eliminarEstudiante(Estudiante estudiante) {
        this.estudiantes.remove(estudiante); // eliminar de la lista en memoria
        estudianteDAO.eliminar(estudiante); // eliminar también de la Base de Datos
        actualizarVista(); // actualizar tabla
    }

    // Obtener la lista de estudiantes
    public List<Estudiante> getEstudiantes() {
        return this.estudiantes;
    }
}