package co.edu.uniquindio.biblioteca_proyecto.view;

import co.edu.uniquindio.biblioteca_proyecto.controller.UsuarioController;
import co.edu.uniquindio.biblioteca_proyecto.model.Usuario;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class UsuarioView {
    private UsuarioController controller;

    public UsuarioView(UsuarioController controller) {
        this.controller = controller;
    }

    public void mostrar() {
        Stage stage = new Stage();
        stage.setTitle("Gestión de Usuarios");

        TableView<Usuario> tablaUsuarios = new TableView<>();
        TableColumn<Usuario, String> colNombre = new TableColumn<>("Nombre");
        colNombre.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getNombre()));
        TableColumn<Usuario, String> colId = new TableColumn<>("ID Usuario");
        colId.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getIdUsuario()));

        tablaUsuarios.getColumns().addAll(colNombre, colId);
        tablaUsuarios.setItems(controller.getUsuariosObservable());

        TextField txtNombre = new TextField();
        txtNombre.setPromptText("Nombre");

        Button btnAgregar = new Button("Agregar");
        btnAgregar.setOnAction(e -> {
            controller.agregarUsuario(txtNombre.getText());
            txtNombre.clear();
        });

        Button btnEliminar = new Button("Eliminar");
        btnEliminar.setOnAction(e -> {
            Usuario usuario = tablaUsuarios.getSelectionModel().getSelectedItem();
            if (usuario != null) {
                controller.eliminarUsuario(usuario);
            }
        });

        HBox formulario = new HBox(10, txtNombre, btnAgregar, btnEliminar);
        formulario.setPadding(new Insets(10));

        BorderPane root = new BorderPane();
        root.setCenter(tablaUsuarios);
        root.setBottom(formulario);

        stage.setScene(new Scene(root, 500, 400));
        stage.show();
    }
}
