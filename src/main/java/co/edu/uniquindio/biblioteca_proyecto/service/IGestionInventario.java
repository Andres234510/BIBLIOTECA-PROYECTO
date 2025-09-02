package co.edu.uniquindio.biblioteca_proyecto.service;

import co.edu.uniquindio.biblioteca_proyecto.model.Libro;

public interface IGestionInventario {
    void gestionarItem(Libro libro);
    void agregarLibro(Libro libro);
    void eliminarLibro(Libro libro);
}