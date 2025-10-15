package com.uniajc.mvn.vista;

import com.uniajc.mvn.controlador.ControladorEstudiante;
import com.uniajc.mvn.modelo.Estudiante;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import java.util.List;

public class VistaEstudianteFX {

    private ControladorEstudiante controlador;
    private ObservableList<Estudiante> estudiantesObservable = FXCollections.observableArrayList();

    @FXML private TableView<Estudiante> tablaEstudiantes;
    @FXML private TableColumn<Estudiante, String> colNombre;
    @FXML private TableColumn<Estudiante, Integer> colEdad;
    @FXML private TextField nombreField;
    @FXML private TextField edadField;
    @FXML private Button agregarBtn;
    @FXML private Button eliminarBtn;
    

    public VistaEstudianteFX() {}

    @FXML
    public void initialize() {
        // Configurar tabla (solo la vinculación de celdas)
        colNombre.setCellValueFactory(cell -> new javafx.beans.property.SimpleStringProperty(cell.getValue().getNombre()));
        colEdad.setCellValueFactory(cell -> new javafx.beans.property.SimpleIntegerProperty(cell.getValue().getEdad()).asObject());

        // Enlazar el ObservableList a la tabla
        tablaEstudiantes.setItems(estudiantesObservable);

        // Botón agregar
        agregarBtn.setOnAction(_ -> agregarEstudiante());

        eliminarBtn.setOnAction(_ -> eliminarEstudiante());
    }

     // Método para asignar el controlador de datos
    public void setControlador(ControladorEstudiante controlador) {
        this.controlador = controlador;
        
        // Inicializar los datos aquí, justo después de que el controlador de datos es asignado.
        if (controlador != null) {
            mostrarDetallesEstudiante(controlador.getEstudiantes());
        }
    }

    // Método para agregar un estudiante
    private void agregarEstudiante() {
        String nombre = nombreField.getText().strip();
        String edadTexto = edadField.getText().strip();
        int edad;

        // Validación para campos vacíos
        if (nombre.isEmpty() && edadTexto.isEmpty()) {
            mostrarAlerta("Campos Vacíos", "Debe ingresar un nombre y una edad para agregar al estudiante.");
            return;
        }
        
        // Validación para campo Nombre vacío (solo si la edad no está vacía)
        if (nombre.isEmpty()) {
            mostrarAlerta("Nombre vacío", "Ingrese un nombre válido.");
            return;
        }

        // Validación para campo Edad vacío (solo si el nombre no está vacío)
        if (edadTexto.isEmpty()) {
            mostrarAlerta("Edad vacía", "Debe ingresar la edad del estudiante.");
            return;
        }
  
        // Validación para campo Nombre (solo contenga letras)
        if (!nombre.matches("^[a-zA-Z\\s]+$")) {
            mostrarAlerta("Nombre Inválido", "El nombre solo puede contener letras y espacios.");
            return;
        }

        // Validación de formato y conversión de Edad
        try {
            edad = Integer.parseInt(edadTexto);
            
            if (edad <= 0) {
                mostrarAlerta("Edad Inválida", "La edad debe ser un número entero positivo.");
                return;
            }
            
        } catch (NumberFormatException e) {
            mostrarAlerta("Edad inválida", "Ingrese un número entero para la edad.");
            return;
        }
        
        // Agregar estudiante
        Estudiante estudiante = new Estudiante(nombre, edad);
        controlador.agregarEstudiante(estudiante);
        nombreField.clear();
        edadField.clear();
        nombreField.requestFocus();
    }

    // Método para eliminar un estudiante
    private void eliminarEstudiante() {
        Estudiante estudianteSeleccionado = tablaEstudiantes.getSelectionModel().getSelectedItem();
        if (estudianteSeleccionado != null) {
            controlador.eliminarEstudiante(estudianteSeleccionado);
        } else {
            mostrarAlerta("Selección inválida", "Seleccione un estudiante para eliminar.");
        }
    }

    public void mostrarDetallesEstudiante(List<Estudiante> estudiantes) {
        estudiantesObservable.setAll(estudiantes);
    }

    private void mostrarAlerta(String titulo, String mensaje) {
    Alert alert = new Alert(Alert.AlertType.ERROR);
    alert.setTitle(titulo);
    alert.setContentText(mensaje);
    alert.showAndWait();
    }
}