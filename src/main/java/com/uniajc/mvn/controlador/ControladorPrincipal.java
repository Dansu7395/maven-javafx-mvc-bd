package com.uniajc.mvn.controlador;

import com.uniajc.mvn.vista.VistaEstudianteFX;
import com.uniajc.mvn.vista.VistaProfesorFX;
import com.uniajc.mvn.vista.VistaCursoFX;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Tab;
import java.io.IOException;

public class ControladorPrincipal {

    // Referencias a los Tabs en el FXML principal
    @FXML private Tab estudiantesTab;
    @FXML private Tab profesoresTab;
    @FXML private Tab cursosTab;

    @FXML
    public void initialize() {
        // Cargar y ensamblar los módulos
        cargarYEnlazarModulos();
    }
    
    private void cargarYEnlazarModulos() {
        try {

            // Módulo Estudiantes
 
            // Crea un nuevo FXMLLoader para el módulo Estudiantes
            FXMLLoader estudianteLoader = new FXMLLoader(getClass().getResource("/VistaEstudiante.fxml"));
            
            // Carga el archivo FXML y obtiene el contenedor raíz
            Parent estudianteContentenedor = estudianteLoader.load();

            // Obtiene la instancia de la vista desde el FXMLLoader
            VistaEstudianteFX vistaEstudiante = estudianteLoader.getController();

            // Crea el controlador de datos
            ControladorEstudiante controladorEstudiante = new ControladorEstudiante(vistaEstudiante);

            // Asigna el controlador de datos a la vista
            vistaEstudiante.setControlador(controladorEstudiante);

            // Asigna el contenido al Tab
            estudiantesTab.setContent(estudianteContentenedor);


            // Módulo Profesores

            FXMLLoader profesorLoader = new FXMLLoader(getClass().getResource("/VistaProfesor.fxml"));
            Parent profesorContenedor = profesorLoader.load();
            VistaProfesorFX vistaProfesor = profesorLoader.getController();

            ControladorProfesor controladorProfesor = new ControladorProfesor(vistaProfesor);
            vistaProfesor.setControlador(controladorProfesor);
            profesoresTab.setContent(profesorContenedor);

            // Módulo Cursos

            FXMLLoader cursoLoader = new FXMLLoader(getClass().getResource("/VistaCurso.fxml"));
            Parent cursoContenedor = cursoLoader.load();
            VistaCursoFX vistaCurso = cursoLoader.getController();

            ControladorCurso controladorCurso = new ControladorCurso(vistaCurso);
            vistaCurso.setControlador(controladorCurso);
            cursosTab.setContent(cursoContenedor);

        } catch (IOException e) {
            System.err.println("Error al cargar un módulo FXML: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
