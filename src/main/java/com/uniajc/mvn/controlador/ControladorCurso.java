package com.uniajc.mvn.controlador;

import java.util.ArrayList;
import java.util.List;
import com.uniajc.mvn.modelo.Curso;
import com.uniajc.mvn.modelo.CursoDAO;
import com.uniajc.mvn.vista.VistaCursoFX;

public class ControladorCurso {
    private List<Curso> cursos;
    private VistaCursoFX vista;
    private CursoDAO cursoDAO;

    public ControladorCurso(VistaCursoFX vista) {
        this.vista = vista;
        this.cursos = new ArrayList<>();
        this.cursoDAO = new CursoDAO();
        this.cursos.addAll(cursoDAO.listar());
    }

    public void actualizarVista() {
        if (vista != null) {
            vista.mostrarDetallesCurso(cursos);
        }
    }

    public void agregarCurso(Curso curso) {
        this.cursos.add(curso);
        cursoDAO.guardar(curso);
        actualizarVista();
    }

    public void eliminarCurso(Curso curso) {
        this.cursos.remove(curso);
        cursoDAO.eliminar(curso);
        actualizarVista();
    }

    public List<Curso> getCursos() { 
        return this.cursos; }
}