package co.edu.uniquindio.biblioteca_proyecto.controller;

import co.edu.uniquindio.biblioteca_proyecto.model.Usuario;
import co.edu.uniquindio.biblioteca_proyecto.service.BibliotecaService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class UsuarioController {
    private BibliotecaService service;
    private ObservableList<Usuario> usuariosObservable;

    public UsuarioController(BibliotecaService service) {
        this.service = service;
        this.usuariosObservable = FXCollections.observableArrayList(service.getUsuarios());
    }

    public ObservableList<Usuario> getUsuariosObservable() {
        return usuariosObservable;
    }

    public void agregarUsuario(String nombre) {
        Usuario usuario = new Usuario(nombre, "U" + (service.getUsuarios().size() + 1));
        service.agregarUsuario(usuario);
        usuariosObservable.add(usuario);
    }

    public void eliminarUsuario(Usuario usuario) {
        service.getUsuarios().remove(usuario);
        usuariosObservable.remove(usuario);
    }
}