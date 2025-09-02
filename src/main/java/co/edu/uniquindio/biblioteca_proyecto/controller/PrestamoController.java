package co.edu.uniquindio.biblioteca_proyecto.controller;

import co.edu.uniquindio.biblioteca_proyecto.model.Libro;
import co.edu.uniquindio.biblioteca_proyecto.model.Prestamo;
import co.edu.uniquindio.biblioteca_proyecto.model.Usuario;
import co.edu.uniquindio.biblioteca_proyecto.service.BibliotecaServices;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.time.LocalDate;

public class PrestamoController {
    private BibliotecaServices service;
    private ObservableList<Prestamo> prestamosObservable;

    public PrestamoController(BibliotecaServices service) {
        this.service = service;
        this.prestamosObservable = FXCollections.observableArrayList(service.getPrestamos());
    }

    public ObservableList<Prestamo> getPrestamosObservable() {
        return prestamosObservable;
    }

    public ObservableList<String> getNombresUsuarios() {
        ObservableList<String> nombres = FXCollections.observableArrayList();
        for (Usuario u : service.getUsuarios()) {
            nombres.add(u.getNombre());
        }
        return nombres;
    }

    public ObservableList<String> getTitulosLibros() {
        ObservableList<String> titulos = FXCollections.observableArrayList();
        for (Libro l : service.getLibros()) {
            if (l.isDisponible()) {
                titulos.add(l.getTitulo());
            }
        }
        return titulos;
    }

    public void registrarPrestamo(String nombreUsuario, String tituloLibro) {
        Usuario usuario = service.getUsuarios().stream()
                .filter(u -> u.getNombre().equals(nombreUsuario))
                .findFirst()
                .orElse(null);

        Libro libro = service.getLibros().stream()
                .filter(l -> l.getTitulo().equals(tituloLibro) && l.isDisponible())
                .findFirst()
                .orElse(null);

        if (usuario != null && libro != null) {
            Prestamo prestamo = new Prestamo(libro, usuario, LocalDate.now(), LocalDate.now().plusDays(7));
            service.registrarPrestamo(prestamo);
            prestamosObservable.add(prestamo);
        }
    }
}
