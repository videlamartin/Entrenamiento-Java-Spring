package com.tallerwebi.dominio;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class TareaServiceImpl implements TareaService {

  private final Long ID_INICIAL = 0L;
  private List<Tarea> tareas;
  private Long proximoid = ID_INICIAL;

  public TareaServiceImpl() {
    this.tareas = new ArrayList<>();
  }

  @Override
  public List<Tarea> obtenerTodas() {
    return this.tareas;
  }

  @Override
  public void agregar(Tarea tarea) {
    tarea.setId(proximoid);
    this.tareas.add(tarea);
    proximoid++;
  }

  @Override
  public void marcarComoCompletada(Long id) {
    Tarea tarea = buscarTareaPorId(id);
    if (tarea != null) {
      tarea.setCompletada(true);
    }
  }

  private Tarea buscarTareaPorId(Long id) {
    for (Tarea tarea : this.tareas) {
      if (tarea.getId().equals(id)) {
        return tarea;
      }
    }
    return null;
  }
}
