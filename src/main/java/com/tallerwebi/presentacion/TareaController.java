package com.tallerwebi.presentacion;

import com.tallerwebi.dominio.Tarea;
import com.tallerwebi.dominio.TareaService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class TareaController {

  private TareaService tareaService;

  @Autowired
  public TareaController(TareaService tareaService) {
    this.tareaService = tareaService;
  }

  @GetMapping("/tareas")
  public ModelAndView listarTareas() {
    List<Tarea> tareas = this.tareaService.obtenerTodas();
    return new ModelAndView("tareas", "tareas", tareas);
  }

  @PostMapping("/tareas")
  public ModelAndView agregarTarea(Tarea tarea) {
    this.tareaService.agregar(tarea);
    return new ModelAndView("redirect:/tareas");
  }

  @PostMapping("/tareas/{id}/completada")
  public ModelAndView completarTarea(@PathVariable Long id) {
    this.tareaService.marcarComoCompletada(id);
    return new ModelAndView("redirect:/tareas");
  }
}
