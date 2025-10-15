package com.uniajc.mvn;

import com.uniajc.mvn.controlador.ControladorPrincipal;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;
import javafx.scene.Parent;

public class Main extends Application {

    @Override
    public void start(Stage stage) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/VistaGeneral.fxml"));
            
            // Crea el controlador principal y lo asigna al FXMLLoader
            ControladorPrincipal controladorGeneral = new ControladorPrincipal();
            loader.setController(controladorGeneral);
            
            // Carga el FXML, llama a initialize() en ControladorPrincipal, y obtiene el nodo raíz.
            Parent root = loader.load();
            
            // Una vez cargado, el initialize() del ControladorPrincipal ejecuta la inyección de datos
            // a los módulos (Estudiantes, Profesores y Cursos) y llena las tablas.
            Scene scene = new Scene(root);
            scene.getStylesheets().add(getClass().getResource("/styles.css").toExternalForm());
            
            stage.setScene(scene);
            stage.show();
            
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
        public static void main(String[] args) {
        launch(args);
    }
}

