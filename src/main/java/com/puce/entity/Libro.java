package com.puce.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
/*Opcional*/
@Table(name = "libros")
public class Libro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Regex: empieza con letra, número, ¿ o ¡; luego letras (\p{L} incluye tildes y ñ),
    // números, espacios y los signos . , : ; ¿ ? ¡ ! ( ) ' -
    @NotBlank(message = "El título es obligatorio")
    @Size(min = 2, max = 100, message = "El título debe tener entre 2 y 100 caracteres")
    @Pattern(regexp = "^[\\p{L}0-9¿¡][\\p{L}0-9 .,:;¿?¡!()'-]*$",
            message = "El título solo admite letras, números, espacios y . , : ; ¿ ? ¡ ! ( ) ' -")
    @Column(unique = true)
    private String titulo;

    // Regex: empieza con letra o número; luego letras, números, espacios y . , & ' -
    // Ej.: "Planeta", "McGraw-Hill", "Simon & Schuster"
    @NotBlank(message = "La editorial es obligatoria")
    @Size(max = 60, message = "La editorial admite como máximo 60 caracteres")
    @Pattern(regexp = "^[\\p{L}0-9][\\p{L}0-9 .,&'-]*$",
            message = "La editorial solo admite letras, números, espacios y . , & ' -")
    private String editorial;

    // Regex: solo letras; varias palabras separadas por UN espacio. Ej.: "Ciencia ficción"
    @NotBlank(message = "El género es obligatorio")
    @Size(min = 3, max = 30, message = "El género debe tener entre 3 y 30 caracteres")
    @Pattern(regexp = "^\\p{L}+( \\p{L}+)*$",
            message = "El género solo admite letras (sin números ni símbolos) y un espacio entre palabras")
    private String genero;

    // Es int: @Pattern no aplica a números. Se valida el rango con @Min/@Max y, si
    // escriben texto, Spring da un error de conversión (ver messages.properties).
    @Min(value = 1, message = "El número de páginas debe ser al menos 1")
    @Max(value = 10000, message = "El número de páginas no puede superar 10000")
    private int numero_paginas;

    // Regex autor: letras, espacio, punto, apóstrofo, guion
    // Ej.: "Gabriel García Márquez", "J. R. R. Tolkien", "Jean-Paul Sartre"
    @NotBlank(message = "El autor es obligatorio")
    @Size(min = 3, max = 60, message = "El autor debe tener entre 3 y 60 caracteres")
    @Pattern(regexp = "^\\p{L}+\\.?([ '-]\\p{L}+\\.?)*$",
            message = "El autor solo admite letras, espacios, punto, apóstrofo y guion")
    private String autor;

    // Regex ISBN-13: 978/979 + 10 dígitos, guion opcional. Ej.: "978-84-376-0494-7"
    @NotBlank(message = "El ISBN es obligatorio")
    @Pattern(regexp = "^97[89](-?\\d){10}$",
            message = "El ISBN debe tener 13 dígitos, empezar con 978 o 979 y puede llevar guiones")
    @Column(length = 17)
    private String isbn;

    // Regex año: 1500 a 2029
    @NotBlank(message = "El año de publicación es obligatorio")
    @Pattern(regexp = "^(1[5-9]\\d{2}|20[0-2]\\d)$",
            message = "El año de publicación debe tener 4 dígitos, entre 1500 y 2029")
    @Column(length = 4)
    private String anio_publicacion;

}
