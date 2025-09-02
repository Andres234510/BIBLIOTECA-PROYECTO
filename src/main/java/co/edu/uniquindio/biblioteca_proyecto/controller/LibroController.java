package co.edu.uniquindio.biblioteca_proyecto.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import co.edu.uniquindio.biblioteca_proyecto.model.Libro;
import co.edu.uniquindio.biblioteca_proyecto.service.BibliotecaServices;

public class LibroController {
    private BibliotecaServices service;
    private ObservableList<Libro> librosObservable;

    public LibroController(BibliotecaServices service) {
        this.service = service;
        this.librosObservable = FXCollections.observableArrayList(service.getLibros());
    }

    public ObservableList<Libro> getLibrosObservable() {
        return librosObservable;
    }

    public void agregarLibro(String titulo, String autor, String isbn) {
        Libro libro = new Libro(titulo, autor, isbn);
        service.agregarLibro(libro);
        librosObservable.add(libro);
    }

    public void eliminarLibro(Libro libro) {
        service.getLibros().remove(libro);
        librosObservable.remove(libro);
    }
}
