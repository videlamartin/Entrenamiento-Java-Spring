package com.tallerwebi.dominio;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class LibroServiceImpl implements LibroService {

    private static final List<Libro> CATALOGO = Arrays.asList(
            new Libro(1900, "Gabriel Garcia Marquez", "Cien años de soledad", 1L),
            new Libro(1944, "Borges", "Fricciones", 2L),
            new Libro(1941, "Jorge Luis Borges", "La biblioteca de Babel", 3L)
    );

    @Override
    public List<Libro> buscar(String texto) {
        if(texto.isEmpty()){return new ArrayList<Libro>();}
        return CATALOGO.stream().filter(libro -> libro.getTitulo().toLowerCase().contains(texto.toLowerCase())
        || libro.getAutor().toLowerCase().contains(texto.toLowerCase())).collect(Collectors.toList());
    }
}
