package co.edu.uniquindio.biblioteca_proyecto.model;

import java.time.LocalDate;

public class Prestamo {
    private Libro libroAsociado;
    private Usuario usuarioAsociado;
    private LocalDate fechaPrestamo;
    private LocalDate fechaDevolucion;

    public Prestamo(Libro libro, Usuario usuario, LocalDate fechaPrestamo, LocalDate fechaDevolucion) {
        this.libroAsociado = libro;
        this.usuarioAsociado = usuario;
        this.fechaPrestamo = fechaPrestamo;
        this.fechaDevolucion = fechaDevolucion;

        libro.prestar();
        usuario.agregarPrestamo(this);
    }

    public Libro getLibroAsociado() {
        return libroAsociado;
    }

    public Usuario getUsuarioAsociado() {
        return usuarioAsociado;
    }

    public LocalDate getFechaPrestamo() {
        return fechaPrestamo;
    }

    public LocalDate getFechaDevolucion() {
        return fechaDevolucion;
    }

    public void devolverLibro() {
        libroAsociado.devolver();
    }
}