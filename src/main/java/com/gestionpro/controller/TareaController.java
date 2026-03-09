package com.gestionpro.controller;

import com.gestionpro.model.Tarea;
import com.gestionpro.repository.TareaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tareas")
public class TareaController {

    @Autowired
    private TareaRepository tareaRepository;

    // Listar todas las tareas (GET)
    @GetMapping
    public List<Tarea> listarTareas() {
        return tareaRepository.findAll();
    }

    // Guardar una tarea nueva (POST)
    @PostMapping
    public Tarea guardarTarea(@RequestBody Tarea tarea) {
        return tareaRepository.save(tarea);
    }
    
    
    // 3. Actualizar una tarea (PUT)
    @PutMapping("/{id}")
    public Tarea actualizar(@PathVariable Long id, @RequestBody Tarea tareaDetalles) {
        Tarea tarea = tareaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("No existe la tarea con ID: " + id));

        tarea.setNombre(tareaDetalles.getNombre());
        tarea.setDescripcion(tareaDetalles.getDescripcion());
        tarea.setPrioridad(tareaDetalles.getPrioridad());

        return tareaRepository.save(tarea);
    }

    // 4. Eliminar una tarea (DELETE)
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        tareaRepository.deleteById(id);
    }
    

@PutMapping("/test")
public String pruebaPut(){
    return "PUT funcionando";
}

@GetMapping("/{id}")
public Tarea obtenerPorId(@PathVariable Long id) {
    return tareaRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("No existe la tarea con ID: " + id));
}

}
