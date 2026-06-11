package com.tallerwebi.presentacion;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;
import static org.mockito.Mockito.*;

import com.tallerwebi.dominio.Tarea;
import com.tallerwebi.dominio.TareaService;
import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.web.servlet.ModelAndView;

public class TareaControllerTest {

  private TareaController tareaController;
  private TareaService tareaServiceMock;

  @BeforeEach
  public void init() {
    tareaServiceMock = mock(TareaService.class);
    tareaController = new TareaController(tareaServiceMock);
  }

  @Test
  public void queAlAccederATareasDevuelveVistaTareas() {
    when(tareaServiceMock.obtenerTodas()).thenReturn(List.of());
    ModelAndView mav = tareaController.listarTareas();
    assertThat(mav.getViewName(), equalToIgnoringCase("tareas"));
  }

  @Test
  public void queAlAccederATareasElModeloTieneLaLista() {
    when(tareaServiceMock.obtenerTodas()).thenReturn(List.of());
    ModelAndView mav = tareaController.listarTareas();
    assertThat(mav.getModel().get("tareas"), instanceOf(List.class));
  }

  @Test
  public void queAlAccederATareasElModeloTieneLaListaConTareas() {
    List<Tarea> tareas = Arrays.asList(new Tarea(1L, "Estudiar"), new Tarea(2L, "Trabajar"));

    when(tareaServiceMock.obtenerTodas()).thenReturn(tareas);

    ModelAndView mav = tareaController.listarTareas();
    assertThat((List<Tarea>) mav.getModel().get("tareas"), hasSize(2));
  }

  @Test
  public void queAlAgregarUnaTareaLlamaAlServicio() {
    Tarea tarea = new Tarea(1L, "Estudiar");
    tareaController.agregarTarea(tarea);
    verify(tareaServiceMock, times(1)).agregar(tarea);
  }

  @Test
  public void queAlAgregarUnaTareaRedireccionaATareas() {
    Tarea tarea = new Tarea(1L, "Estudiar");
    ModelAndView mav = tareaController.agregarTarea(tarea);
    assertThat(mav.getViewName(), equalToIgnoringCase("redirect:/tareas"));
  }

  @Test
  public void queAlMarcarComoCompletadaLlamaAlServicio() {
    tareaController.completarTarea(1L);
    verify(tareaServiceMock, times(1)).marcarComoCompletada(1L);
  }

  @Test
  public void queAlMarcarComoCompletadaRedireccionaATareas() {
    ModelAndView mav = tareaController.completarTarea(1L);
    assertThat(mav.getViewName(), equalToIgnoringCase("redirect:/tareas"));
  }
}
