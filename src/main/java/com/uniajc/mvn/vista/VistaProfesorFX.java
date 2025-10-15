package com.uniajc.mvn.vista;

import com.uniajc.mvn.controlador.ControladorProfesor;
import com.uniajc.mvn.modelo.Profesor;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import java.util.List;

public class VistaProfesorFX {
    private ControladorProfesor controlador;
    private ObservableList<Profesor> profesoresObservable = FXCollections.observableArrayList();

    @FXML private TableView<Profesor> tablaProfesores;
    @FXML private TableColumn<Profesor, String> colNombre;
    @FXML private TableColumn<Profesor, String> colAsignatura;
    @FXML private TextField nombreField;
    @FXML private TextField asignaturaField;
    @FXML private Button agregarBtn;
    @FXML private Button eliminarBtn;

    public VistaProfesorFX() {}

    @FXML
    public void initialize() {
        // Configurar tabla (solo la vinculación de celdas)
        colNombre.setCellValueFactory(cell -> new javafx.beans.property.SimpleStringProperty(cell.getValue().getNombre()));
        colAsignatura.setCellValueFactory(cell -> new javafx.beans.property.SimpleStringProperty(cell.getValue().getAsignatura()));

        // Enlazar el ObservableList a la tabla
        tablaProfesores.setItems(profesoresObservable);

        // Botón agregar
        agregarBtn.setOnAction(_ -> agregarProfesor());

        eliminarBtn.setOnAction(_ -> eliminarProfesor());
    }

     // Método para asignar el controlador de datos
    public void setControlador(ControladorProfesor controlador) { 
    this.controlador = controlador; 
        
        // Inicializar los datos aquí, justo después de que el controlador de datos es asignado.
        if (controlador != null) {
            mostrarDetallesProfesor(controlador.getProfesores());
        }
    }

    // Método para agregar un profesor
    private void agregarProfesor() {
        String nombre = nombreField.getText().strip();
        String asignatura = asignaturaField.getText().strip();
        
        
        if(nombre.isEmpty() || asignatura.isEmpty()) {
            mostrarAlerta("Campos Vacíos", "Debe ingresar un nombre y una edad para agregar al estudiante.");
            return;}

        
        Profesor profesor = new Profesor(nombre, asignatura);
        controlador.agregarProfesor(profesor);
        nombreField.clear();
        asignaturaField.clear();
    }

    // Método para eliminar un profesor
    private void eliminarProfesor() {
        Profesor profesorSeleccionado = tablaProfesores.getSelectionModel().getSelectedItem();
        if (profesorSeleccionado != null) {
            controlador.eliminarProfesor(profesorSeleccionado);
        } else {
            mostrarAlerta("Selección Inválida", "Debe seleccionar un profesor para eliminar.");
        }
    }

    public void mostrarDetallesProfesor(List<Profesor> profesores) {
        profesoresObservable.setAll(profesores);
    }
      
    private void mostrarAlerta(String titulo, String mensaje) {
    Alert alert = new Alert(Alert.AlertType.ERROR);
    alert.setTitle(titulo);
    alert.setContentText(mensaje);
    alert.showAndWait();
    }  
}
