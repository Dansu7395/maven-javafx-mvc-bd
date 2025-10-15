package com.uniajc.mvn.vista;

import com.uniajc.mvn.controlador.ControladorCurso;
import com.uniajc.mvn.modelo.Curso;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import java.util.List;

public class VistaCursoFX {

    private ControladorCurso controlador;
    private ObservableList<Curso> cursosObservable = FXCollections.observableArrayList();

    @FXML private TableView<Curso> tablaCursos;
    @FXML private TableColumn<Curso, String> colNombre;
    @FXML private TableColumn<Curso, Integer> colCodigo;
    @FXML private TextField nombreField;
    @FXML private TextField codigoField;
    @FXML private Button agregarBtn;
    @FXML private Button eliminarBtn;

    public VistaCursoFX() {}

    @FXML
    public void initialize() {
        // Configurar tabla (solo la incluir celdas)
        colNombre.setCellValueFactory(cell -> new javafx.beans.property.SimpleStringProperty(cell.getValue().getNombre()));
        colCodigo.setCellValueFactory(cell -> new javafx.beans.property.SimpleIntegerProperty(cell.getValue().getCodigo()).asObject());

        // Enlazar el ObservableList a la tabla
        tablaCursos.setItems(cursosObservable);

        // Botón agregar
        agregarBtn.setOnAction(_ -> agregarCurso());

        // Botón eliminar
        eliminarBtn.setOnAction(_ -> eliminarCurso()); 
    }

     // Método para asignar el controlador de datos
    public void setControlador(ControladorCurso controlador) {
        this.controlador = controlador;
        
        // Inicializar los datos aquí, justo después de que el controlador de datos es asignado.
        if (controlador != null) {
            mostrarDetallesCurso(controlador.getCursos());
        }
    }

    // Método para mostrar los detalles de los cursos en la tabla
    public void mostrarDetallesCurso(List<Curso> cursos) {
        cursosObservable.setAll(cursos);
    }

    // Método para agregar un curso
    private void agregarCurso() {
        String nombre = nombreField.getText().strip();
        String codigoTexto = codigoField.getText().strip();
        int codigo;

        // Validación para campos vacíos
        if (nombre.isEmpty() && codigoTexto.isEmpty()) {
            mostrarAlerta("Campos Vacíos", "Debe ingresar un nombre y un código para agregar el curso.");
            return;
        }

        // Validación para campo Nombre vacío (solo si el código no está vacío)
        if (nombre.isEmpty()) {
            mostrarAlerta("Nombre vacío", "Ingrese un nombre válido.");
            return;
        }

        // Validación para campo Código vacío (solo si el nombre no está vacío)
        if (codigoTexto.isEmpty()) {
            mostrarAlerta("Código vacío", "Debe ingresar el código del curso.");
            return;
        }
  
        // Validación para campo Nombre (solo contenga letras)
        if (!nombre.matches("^[a-zA-Z\\s]+$")) {
            mostrarAlerta("Nombre Inválido", "El nombre solo puede contener letras y espacios.");
            return;
        }

        // Validación de formato y conversión de Código
        try {
            codigo = Integer.parseInt(codigoTexto);

            if (codigo <= 0) {
                mostrarAlerta("Código Inválido", "El código debe ser un número entero positivo.");
                return;
            }
            
        } catch (NumberFormatException e) {
            mostrarAlerta("Código inválido", "Ingrese un número entero para el código.");
            return;
        }
        
        // Agregar curso
        Curso estudiante = new Curso(nombre, codigo);
        controlador.agregarCurso(estudiante);
        nombreField.clear();
        codigoField.clear();
        nombreField.requestFocus();
    }

    // Método para eliminar un curso
    private void eliminarCurso() {
        Curso cursoSeleccionado = tablaCursos.getSelectionModel().getSelectedItem();
        if (cursoSeleccionado != null) {
            controlador.eliminarCurso(cursoSeleccionado);
        } else {
            mostrarAlerta("Selección inválida", "Seleccione un curso para eliminar.");
        }
    }

    private void mostrarAlerta(String titulo, String mensaje) {
    Alert alert = new Alert(Alert.AlertType.ERROR);
    alert.setTitle(titulo);
    alert.setContentText(mensaje);
    alert.showAndWait();
    }
}