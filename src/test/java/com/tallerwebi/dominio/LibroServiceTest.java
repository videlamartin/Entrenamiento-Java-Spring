package com.tallerwebi.dominio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class LibroServiceTest {

    private LibroService libroService;

    @BeforeEach
    public void init() {
        libroService = new LibroServiceImpl();
    }

    @Test
    public void buscarPorTituloExactoDebeRetornarUnLibro() {
        List<Libro> libros = libroService.buscar("Cien años de soledad");
        assertThat(libros, hasSize(1));
    }

    @Test
    public void buscarPorAutorDebeRetornarUnaListaConAlmenosUnLibro() {
        List<Libro> libros = libroService.buscar("Borges");
        assertThat(libros, not(empty()));
    }

    @Test
    public void buscarPorTituloIgnorandoSiElTextoIngresadoTieneMayusuclasOMinusculas(){
        List<Libro> libros = libroService.buscar("cIen AÑOS De SOLeDAD");
        assertThat(libros, hasSize(1));
    }

    @Test
    public void buscarPorTituloAunqueElTextoIngresadoSeaParcial(){
        List<Libro> libros = libroService.buscar("cien años");
        assertThat(libros, hasSize(1));
    }

    @Test
    public void cuandoSeBuscaIngresandoUnCampoVacioMeDevuelveUnaListaVacia(){
        List<Libro> libros = libroService.buscar("");
        assertThat(libros, empty());
    }
}
