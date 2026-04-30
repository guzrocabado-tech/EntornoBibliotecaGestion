package com.biblioteca;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class BibliotecaTest {
    private Biblioteca biblioteca;

    @Before
    public void setUp() {
        biblioteca = new Biblioteca();
    }

    @Test
    public void testAñadirLibro() {
        Libro libro = new Libro("Test Libro");
        biblioteca.añadirLibro(libro);
        assertEquals(1, biblioteca.getNumeroLibros());
    }

    @Test
    public void testObtenerLibro() {
        Libro libro = new Libro("Don Quijote");
        biblioteca.añadirLibro(libro);
        Libro obtenido = biblioteca.obtenerLibro("Don Quijote");
        assertNotNull(obtenido);
        assertEquals("Don Quijote", obtenido.getTitulo());
    }

    @Test
    public void testGetNumeroLibros() {
        Libro libro1 = new Libro("Libro 1");
        Libro libro2 = new Libro("Libro 2");
        biblioteca.añadirLibro(libro1);
        biblioteca.añadirLibro(libro2);
        assertEquals(2, biblioteca.getNumeroLibros());
    }

    @Test
    public void testObtenerLibrosPrestados() {
        Libro libro1 = new Libro("Libro 1");
        Libro libro2 = new Libro("Libro 2");
        biblioteca.añadirLibro(libro1);
        biblioteca.añadirLibro(libro2);
        
        libro1.prestar();
        
        assertEquals(1, biblioteca.obtenerLibrosPrestados().size());
        assertTrue(biblioteca.obtenerLibrosPrestados().contains(libro1));
    }
}
