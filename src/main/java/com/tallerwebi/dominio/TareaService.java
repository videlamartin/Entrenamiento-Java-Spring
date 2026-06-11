package com.tallerwebi.dominio;

import java.util.List;

public interface TareaService {
  List<Tarea> obtenerTodas();
  void agregar(Tarea tarea);
  void marcarComoCompletada(Long id);
}
