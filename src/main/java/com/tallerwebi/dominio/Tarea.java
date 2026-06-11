package com.tallerwebi.dominio;

public class Tarea {

  private Long id;
  private String nombre;
  private boolean completada;

  public Tarea(Long id, String nombre) {
    this.id = id;
    this.nombre = nombre;
    this.completada = false;
  }

  public Tarea() {}

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public boolean isCompletada() {
    return completada;
  }

  public void setCompletada(boolean completada) {
    this.completada = completada;
  }

  public String getNombre() {
    return nombre;
  }

  public void setNombre(String nombre) {
    this.nombre = nombre;
  }
}
