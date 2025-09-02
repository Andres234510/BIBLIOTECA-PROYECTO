package co.edu.uniquindio.biblioteca_proyecto.view;

import co.edu.uniquindio.biblioteca_proyecto.controller.PrestamoController;
import co.edu.uniquindio.biblioteca_proyecto.model.Prestamo;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class PrestamoView {
    private PrestamoController controller;

    public PrestamoView(PrestamoController controller) {
        this.controller = controller;
    }

    public void mostrar() {
        Stage stage = new Stage();
        stage.setTitle("Gestión de Préstamos");

        TableView<Prestamo> tablaPrestamos = new TableView<>();
        TableColumn<Prestamo, String> colUsuario = new TableColumn<>("Usuario");
        colUsuario.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getUsuarioAsociado().getNombre()));
        TableColumn<Prestamo, String> colLibro = new TableColumn<>("Libro");
        colLibro.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getLibroAsociado().getTitulo()));
        TableColumn<Prestamo, String> colFecha = new TableColumn<>("Fecha Préstamo");
        colFecha.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getFechaPrestamo().toString()));

        tablaPrestamos.getColumns().addAll(colUsuario, colLibro, colFecha);
        tablaPrestamos.setItems(controller.getPrestamosObservable());

        ComboBox<String> cbUsuarios = new ComboBox<>();
        cbUsuarios.setPromptText("Seleccione Usuario");
        cbUsuarios.setItems(controller.getNombresUsuarios());

        ComboBox<String> cbLibros = new ComboBox<>();
        cbLibros.setPromptText("Seleccione Libro");
        cbLibros.setItems(controller.getTitulosLibros());

        Button btnRegistrar = new Button("Registrar Préstamo");
        btnRegistrar.setOnAction(e -> {
            String usuario = cbUsuarios.getValue();
            String libro = cbLibros.getValue();
            if (usuario != null && libro != null) {
                controller.registrarPrestamo(usuario, libro);
                cbUsuarios.setValue(null);
                cbLibros.setValue(null);
            }
        });

        HBox formulario = new HBox(10, cbUsuarios, cbLibros, btnRegistrar);
        formulario.setPadding(new Insets(10));

        BorderPane root = new BorderPane();
        root.setCenter(tablaPrestamos);
        root.setBottom(formulario);

        stage.setScene(new Scene(root, 600, 400));
        stage.show();
    }
}
