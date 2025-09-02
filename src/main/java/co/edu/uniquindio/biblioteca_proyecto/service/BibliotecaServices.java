package co.edu.uniquindio.biblioteca_proyecto.service;

import co.edu.uniquindio.biblioteca_proyecto.model.Libro;
import co.edu.uniquindio.biblioteca_proyecto.model.Prestamo;
import co.edu.uniquindio.biblioteca_proyecto.model.Usuario;

import java.util.ArrayList;
import java.util.List;

public class BibliotecaServices {
    private List<Usuario> usuarios = new ArrayList<>();
    private List<Libro> libros = new ArrayList<>();
    private List<Prestamo> prestamos = new ArrayList<>();

    public void agregarUsuario(Usuario usuario) {
        usuarios.add(usuario);
    }

    public void agregarLibro(Libro libro) {
        libros.add(libro);
    }

    public void registrarPrestamo(Prestamo prestamo) {
        prestamos.add(prestamo);
    }

    public List<Usuario> getUsuarios() {
        return usuarios;
    }

    public List<Libro> getLibros() {
        return libros;
    }

    public List<Prestamo> getPrestamos() {
        return prestamos;
    }
}
