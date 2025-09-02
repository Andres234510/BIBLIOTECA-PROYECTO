package co.edu.uniquindio.biblioteca_proyecto.service;

import co.edu.uniquindio.biblioteca_proyecto.model.Bibliotecario;
import co.edu.uniquindio.biblioteca_proyecto.model.Libro;
import co.edu.uniquindio.biblioteca_proyecto.model.Usuario;

import java.time.LocalDate;

public interface IPrestamoServices {
    void realizarPrestamo(Libro libroAsociado, Usuario usuarioAsociado,
                          Bibliotecario bibliotecario);
    void eliminarPrestamo(Libro libroAsociado, Usuario usuarioAsociado,
                          Bibliotecario bibliotecario);
}