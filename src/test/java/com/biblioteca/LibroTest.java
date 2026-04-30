package com.biblioteca;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class LibroTest {
    private Libro libro;

    @Before
    public void setUp() {
        libro = new Libro("Test Libro");
    }

    @Test
    public void testCrearLibro() {
        assertEquals("Test Libro", libro.getTitulo());
        assertFalse(libro.isPrestado());
    }

    @Test
    public void testPrestarLibro() {
        libro.prestar();
        assertTrue(libro.isPrestado());
    }

    @Test
    public void testDevolverLibro() {
        libro.prestar();
        assertTrue(libro.isPrestado());
        
        libro.devolver();
        assertFalse(libro.isPrestado());
    }

    @Test(expected = IllegalStateException.class)
    public void testPrestarLibroYaPrestado() {
        libro.prestar();
        libro.prestar(); // Debe lanzar excepción
    }

    @Test(expected = IllegalStateException.class)
    public void testDevolverLibroNoPrestado() {
        libro.devolver(); // Debe lanzar excepción
    }
}
