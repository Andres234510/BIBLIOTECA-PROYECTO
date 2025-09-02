package co.edu.uniquindio.biblioteca_proyecto;

import co.edu.uniquindio.biblioteca_proyecto.controller.BibliotecaController;
import co.edu.uniquindio.biblioteca_proyecto.controller.LibroController;
import co.edu.uniquindio.biblioteca_proyecto.controller.PrestamoController;
import co.edu.uniquindio.biblioteca_proyecto.controller.UsuarioController;
import co.edu.uniquindio.biblioteca_proyecto.view.LibroView;
import co.edu.uniquindio.biblioteca_proyecto.view.PrestamoView;
import co.edu.uniquindio.biblioteca_proyecto.view.UsuarioView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class BibliotecaApp extends Application {

    @Override
    public void start(Stage primaryStage) {
        BibliotecaController controller = new BibliotecaController();

        Button btnLibros = new Button("Gestionar Libros");
        Button btnUsuarios = new Button("Gestionar Usuarios");
        Button btnPrestamos = new Button("Gestionar Préstamos");

        // Evento para libros
        btnLibros.setOnAction(e -> {
            LibroController libroController = new LibroController(controller.getService());
            new LibroView(libroController).mostrar();
        });

        // Evento para usuarios
        btnUsuarios.setOnAction(e -> {
            UsuarioController usuarioController = new UsuarioController(controller.getService());
            new UsuarioView(usuarioController).mostrar();
        });

        // Evento para préstamos
        btnPrestamos.setOnAction(e -> {
            PrestamoController prestamoController = new PrestamoController(controller.getService());
            new PrestamoView(prestamoController).mostrar();
        });

        VBox layout = new VBox(15, btnLibros, btnUsuarios, btnPrestamos);
        Scene scene = new Scene(layout, 400, 250);

        primaryStage.setTitle("Sistema de Gestión de Biblioteca");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
