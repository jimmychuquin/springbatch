package sistema_notas.controllers;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import sistema_notas.entities.Estudiante;
import sistema_notas.services.EstudianteService;

import java.util.List;

@RestController
@RequestMapping("/api/estudiante")
@CrossOrigin("*")

public class EstudianteController {

    private final EstudianteService estudianteService;

    @Autowired
    public EstudianteController(EstudianteService estudianteService) {
        this.estudianteService = estudianteService;
    }

    @GetMapping
    public List<Estudiante> obtenerTodosEstudiantes() {
        return estudianteService.obtenerTodosEstudiantes();
    }

    @GetMapping("/{cedula_est}")
    public Estudiante buscarEstudiantePorCedula(@PathVariable String cedula_est) {
        return estudianteService.buscarEstudiantePorCedula(cedula_est);
    }

    @PostMapping
    public Estudiante agregarEstudiante(@RequestBody Estudiante estudiante) {
        return estudianteService.agregarEstudiante(estudiante);
    }

    @PutMapping("/{cedula_est}")
    public Estudiante actualizarEstudiante(@PathVariable String cedula_est, @RequestBody Estudiante estudiante) {
        return estudianteService.actualizarEstudiante(cedula_est, estudiante);
    }

    @DeleteMapping("/{cedula_est}")
    public void eliminarEstudiante(@PathVariable String cedula_est) {
        estudianteService.eliminarEstudiante(cedula_est);
    }
}

