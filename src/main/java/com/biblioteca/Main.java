package com.biblioteca;

public class Main {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();
        
        Libro libro1 = new Libro("Irene");
        Libro libro2 = new Libro("Don Quijote");
        
        biblioteca.añadirLibro(libro1);
        biblioteca.añadirLibro(libro2);
        
        System.out.println("Libros en biblioteca: " + biblioteca.getNumeroLibros());
        System.out.println("Primer libro: " + libro1.getTitulo());
        
        libro1.prestar();
        System.out.println(libro1.getTitulo() + " prestado: " + libro1.isPrestado());
        
        libro1.devolver();
        System.out.println(libro1.getTitulo() + " prestado: " + libro1.isPrestado());
    }
}
