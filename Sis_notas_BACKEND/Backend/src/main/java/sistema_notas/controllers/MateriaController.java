package sistema_notas.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import sistema_notas.entities.Materia;
import sistema_notas.services.EstudianteService;
import sistema_notas.services.MateriaService;

import java.util.List;


@RestController
@RequestMapping("/api/materia")
public class MateriaController {


    private final MateriaService materiaService;

    @Autowired
    public MateriaController(MateriaService materiaService) {
        this.materiaService = materiaService;
    }

    @GetMapping
    public List<Materia> obtenerTodaMateria() {
        return materiaService.obtenerTodaMateria();
    }

    @GetMapping("/{codigo_mat}")
    public Materia buscarMateriaCodigo(@PathVariable Integer codigo_mat) {
        return materiaService.buscarMateriaCodigo(codigo_mat);
    }

    @PostMapping
    public Materia agregarMateria(@RequestBody Materia materia) {
        return materiaService.agregarMateria(materia);
    }

    @PutMapping("/{codigo_mat}")
    public Materia actualizarMateria(@PathVariable Integer codigo_mat, @RequestBody Materia materia) {
        return materiaService.actualizarMateria(codigo_mat, materia);
    }

    @DeleteMapping("/{codigo_mat}")
    public void eliminarMateria(@PathVariable Integer codigo_mat) {
        materiaService.eliminarMateria(codigo_mat);
    }
}
