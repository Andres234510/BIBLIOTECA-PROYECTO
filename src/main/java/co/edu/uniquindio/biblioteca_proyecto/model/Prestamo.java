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

    public Prestamo(Libro libroAsociado, Usuario usuarioAsociado,
                    Bibliotecario bibliotecario) {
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

    public void setFechaDevolucion(LocalDate now) {
    }

    public void setLibroAsociado(Libro libroAsociado) {
        this.libroAsociado = libroAsociado;
    }

    public void setUsuarioAsociado(Usuario usuarioAsociado) {
        this.usuarioAsociado = usuarioAsociado;
    }

    public void setFechaPrestamo(LocalDate fechaPrestamo) {
        this.fechaPrestamo = fechaPrestamo;
    }
}