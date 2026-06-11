package com.tallerwebi.dominio;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TareaServiceTest {

  private TareaService tareaService;

  @BeforeEach
  public void init() {
    tareaService = new TareaServiceImpl();
  }

  // obtenerTodas
  @Test
  public void queAlObtenerTodasLasTareasDevuelveUnaLista() {
    List<Tarea> tareas = tareaService.obtenerTodas();
    assertThat(tareas, instanceOf(List.class));
  }

  @Test
  public void queAlObtenerTodasLasTareasInicialmenteEstaVacia() {
    List<Tarea> tareas = tareaService.obtenerTodas();
    assertThat(tareas, hasSize(0));
  }

  // agregar
  @Test
  public void queAlAgregarUnaTareaLaListaTieneUnElemento() {
    tareaService.agregar(new Tarea(1L, "Estudiar"));
    assertThat(tareaService.obtenerTodas(), hasSize(1));
  }

  @Test
  public void queAlAgregarDosTareasLaListaTieneDosElementos() {
    tareaService.agregar(new Tarea(1L, "Estudiar"));
    tareaService.agregar(new Tarea(2L, "Trabajar"));
    assertThat(tareaService.obtenerTodas(), hasSize(2));
  }

  // marcarComoCompletada
  @Test
  public void queAlMarcarUnaTareaComoCompletadaElEstadoCambia() {
    tareaService.agregar(new Tarea(1L, "Estudiar"));
    tareaService.marcarComoCompletada(1L);
    Tarea tarea = tareaService.obtenerTodas().get(0);
    assertThat(tarea.isCompletada(), equalTo(true));
  }

  @Test
  public void queAlMarcarUnaTareaInexistenteNoLanzaExcepcion() {
    tareaService.agregar(new Tarea(1L, "Estudiar"));
    tareaService.marcarComoCompletada(99L);
    assertThat(tareaService.obtenerTodas().get(0).isCompletada(), equalTo(false));
  }
}
