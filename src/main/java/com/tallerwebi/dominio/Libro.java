package com.tallerwebi.dominio;

public class Libro {
    private Long id;
    private String titulo;
    private String autor;
    private int anio;

    public Libro(int anio, String autor, String titulo, Long id) {
        this.anio = anio;
        this.autor = autor;
        this.titulo = titulo;
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }
}
