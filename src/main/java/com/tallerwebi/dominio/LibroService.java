package com.tallerwebi.dominio;

import java.util.List;

public interface LibroService {
    List<Libro> buscar(String TituloOAutor);
}
