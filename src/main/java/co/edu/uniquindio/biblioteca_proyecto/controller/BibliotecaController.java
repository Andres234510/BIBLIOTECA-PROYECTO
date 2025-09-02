package co.edu.uniquindio.biblioteca_proyecto.controller;

import co.edu.uniquindio.biblioteca_proyecto.model.Libro;
import co.edu.uniquindio.biblioteca_proyecto.model.Prestamo;
import co.edu.uniquindio.biblioteca_proyecto.model.Usuario;
import co.edu.uniquindio.biblioteca_proyecto.service.BibliotecaServices;
import javafx.scene.control.Alert;
import javafx.scene.control.TextInputDialog;

import java.util.Optional;

public class BibliotecaController {
    private BibliotecaServices service;

    public BibliotecaController() {
        this.service = new BibliotecaServices();
    }

    public void mostrarGestionLibros() {
        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Gestión de Libros");
        dialog.setHeaderText("Añadir un nuevo libro");
        dialog.setContentText("Ingrese título del libro:");

        Optional<String> result = dialog.showAndWait();
        result.ifPresent(titulo -> {
            Libro libro = new Libro(titulo, "Autor Desconocido", "ISBN-0000");
            service.agregarLibro(libro);

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Libro agregado");
            alert.setHeaderText(null);
            alert.setContentText("Libro '" + libro.getTitulo() + "' agregado con éxito.");
            alert.showAndWait();
        });
    }

    public void mostrarGestionUsuarios() {
        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Gestión de Usuarios");
        dialog.setHeaderText("Añadir un nuevo usuario");
        dialog.setContentText("Ingrese nombre del usuario:");

        Optional<String> result = dialog.showAndWait();
        result.ifPresent(nombre -> {
            Usuario usuario = new Usuario(nombre, "U" + (service.getUsuarios().size() + 1));
            service.agregarUsuario(usuario);

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Usuario agregado");
            alert.setHeaderText(null);
            alert.setContentText("Usuario '" + usuario.getNombre() + "' agregado con éxito.");
            alert.showAndWait();
        });
    }

    public void mostrarGestionPrestamos() {
        if (service.getUsuarios().isEmpty() || service.getLibros().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Error");
            alert.setHeaderText(null);
            alert.setContentText("Debe haber al menos un usuario y un libro para registrar un préstamo.");
            alert.showAndWait();
            return;
        }

        Usuario usuario = service.getUsuarios().get(0);
        Libro libro = service.getLibros().get(0);

        Prestamo prestamo = new Prestamo(libro, usuario, java.time.LocalDate.now(),
                java.time.LocalDate.now().plusDays(7));

        service.registrarPrestamo(prestamo);

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Préstamo registrado");
        alert.setHeaderText(null);
        alert.setContentText("Se registró el préstamo de '" + libro.getTitulo() +
                "' al usuario '" + usuario.getNombre() + "'.");
        alert.showAndWait();
    }

    public BibliotecaServices getService() {
        return null;
    }
}
