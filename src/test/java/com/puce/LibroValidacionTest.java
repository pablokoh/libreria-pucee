package com.puce;

import com.puce.entity.Libro;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

// Prueba de las regex de Libro (sin base de datos)
class LibroValidacionTest {

    private final Validator validator = Validation.buildDefaultValidatorFactory().getValidator();

    private Libro libroValido() {
        Libro libro = new Libro();
        libro.setTitulo("Cien años de soledad");
        libro.setEditorial("Sudamericana");
        libro.setGenero("Realismo mágico");
        libro.setNumero_paginas(471);
        libro.setAutor("Gabriel García Márquez");
        libro.setIsbn("978-84-376-0494-7");
        libro.setAnio_publicacion("1967");
        return libro;
    }

    private Set<ConstraintViolation<Libro>> errores(Libro libro, String campo) {
        return validator.validateProperty(libro, campo);
    }

    @Test
    void libroCompletoEsValido() {
        assertTrue(validator.validate(libroValido()).isEmpty());
    }

    @ParameterizedTest
    @ValueSource(strings = {"Gabriel García Márquez", "J. R. R. Tolkien", "Jean-Paul Sartre", "O'Connor"})
    void autorValido(String autor) {
        Libro libro = libroValido();
        libro.setAutor(autor);
        assertTrue(errores(libro, "autor").isEmpty());
    }

    @ParameterizedTest
    @ValueSource(strings = {"Autor123", "Ana  Pérez", "-Ana", "Ana@Pérez", "  "})
    void autorInvalido(String autor) {
        Libro libro = libroValido();
        libro.setAutor(autor);
        assertTrue(errores(libro, "autor").size() >= 1);
    }

    @ParameterizedTest
    @ValueSource(strings = {"9788437604947", "978-84-376-0494-7", "979-10-90636-07-1"})
    void isbnValido(String isbn) {
        Libro libro = libroValido();
        libro.setIsbn(isbn);
        assertTrue(errores(libro, "isbn").isEmpty());
    }

    @ParameterizedTest
    @ValueSource(strings = {"977-84-376-0494-7", "978843760494", "978--84-376-0494-7", "978-84-376-0494-", "97884376049X7"})
    void isbnInvalido(String isbn) {
        Libro libro = libroValido();
        libro.setIsbn(isbn);
        assertEquals(1, errores(libro, "isbn").size());
    }

    @ParameterizedTest
    @ValueSource(strings = {"1500", "1967", "2026", "2029"})
    void anioValido(String anio) {
        Libro libro = libroValido();
        libro.setAnio_publicacion(anio);
        assertTrue(errores(libro, "anio_publicacion").isEmpty());
    }

    @ParameterizedTest
    @ValueSource(strings = {"1499", "2030", "967", "19670", "año"})
    void anioInvalido(String anio) {
        Libro libro = libroValido();
        libro.setAnio_publicacion(anio);
        assertEquals(1, errores(libro, "anio_publicacion").size());
    }
}
