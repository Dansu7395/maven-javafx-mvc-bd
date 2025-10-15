package com.uniajc.mvn.controlador;

import java.util.ArrayList;
import java.util.List;
import com.uniajc.mvn.modelo.Profesor;
import com.uniajc.mvn.modelo.ProfesorDAO;
import com.uniajc.mvn.vista.VistaProfesorFX;

public class ControladorProfesor {
    private List<Profesor> profesores;
    private VistaProfesorFX vista;
    private ProfesorDAO profesorDAO;

    public ControladorProfesor(VistaProfesorFX vista) {
        this.vista = vista;
        this.profesores = new ArrayList<>();
        this.profesorDAO = new ProfesorDAO();
        this.profesores.addAll(profesorDAO.listar());
    }

    public void actualizarVista() {
        if (vista != null) {
            vista.mostrarDetallesProfesor(profesores);
        }
    }

    public void agregarProfesor(Profesor profesor) {
        this.profesores.add(profesor);
        profesorDAO.guardar(profesor);
        actualizarVista();
    }

    public void eliminarProfesor(Profesor profesor) {
        this.profesores.remove(profesor);
        profesorDAO.eliminar(profesor);
        actualizarVista();
    }

    public List<Profesor> getProfesores() { 
        return this.profesores; 
    }
}

