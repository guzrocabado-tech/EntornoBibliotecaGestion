package com.biblioteca;

import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private final List<Libro> libros;

    public Biblioteca() {
        this.libros = new ArrayList<>();
    }

    public void añadirLibro(Libro libro) {
        libros.add(libro);
    }

    public int getNumeroLibros() {
        return libros.size();
    }

    public Libro obtenerLibro(String titulo) {
        return libros.stream()
                .filter(l -> l.getTitulo().equals(titulo))
                .findFirst()
                .orElse(null);
    }

    public List<Libro> obtenerLibrosPrestados() {
        return libros.stream()
                .filter(Libro::isPrestado)
                .toList();
    }
}
