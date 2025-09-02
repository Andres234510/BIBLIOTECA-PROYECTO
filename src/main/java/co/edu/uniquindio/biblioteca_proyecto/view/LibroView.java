package co.edu.uniquindio.biblioteca_proyecto.view;

import co.edu.uniquindio.biblioteca_proyecto.controller.LibroController;
import co.edu.uniquindio.biblioteca_proyecto.model.Libro;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class LibroView {
    private LibroController controller;

    public LibroView(LibroController controller) {
        this.controller = controller;
    }

    public void mostrar() {
        Stage stage = new Stage();
        stage.setTitle("Gestión de Libros");

        TableView<Libro> tablaLibros = new TableView<>();
        TableColumn<Libro, String> colTitulo = new TableColumn<>("Título");
        colTitulo.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getTitulo()));
        TableColumn<Libro, String> colAutor = new TableColumn<>("Autor");
        colAutor.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getAutor()));
        TableColumn<Libro, String> colIsbn = new TableColumn<>("ISBN");
        colIsbn.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getIsbn()));

        tablaLibros.getColumns().addAll(colTitulo, colAutor, colIsbn);
        tablaLibros.setItems(controller.getLibrosObservable());

        TextField txtTitulo = new TextField();
        txtTitulo.setPromptText("Título");
        TextField txtAutor = new TextField();
        txtAutor.setPromptText("Autor");
        TextField txtIsbn = new TextField();
        txtIsbn.setPromptText("ISBN");

        Button btnAgregar = new Button("Agregar");
        btnAgregar.setOnAction(e -> {
            controller.agregarLibro(txtTitulo.getText(), txtAutor.getText(), txtIsbn.getText());
            txtTitulo.clear();
            txtAutor.clear();
            txtIsbn.clear();
        });

        Button btnEliminar = new Button("Eliminar");
        btnEliminar.setOnAction(e -> {
            Libro libro = tablaLibros.getSelectionModel().getSelectedItem();
            if (libro != null) {
                controller.eliminarLibro(libro);
            }
        });

        HBox formulario = new HBox(10, txtTitulo, txtAutor, txtIsbn, btnAgregar, btnEliminar);
        formulario.setPadding(new Insets(10));

        BorderPane root = new BorderPane();
        root.setCenter(tablaLibros);
        root.setBottom(formulario);

        stage.setScene(new Scene(root, 600, 400));
        stage.show();
    }
}
