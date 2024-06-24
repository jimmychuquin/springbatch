package sistema_notas.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import sistema_notas.entities.Docente;
import sistema_notas.entities.Estudiante;
import sistema_notas.services.DocenteService;
import sistema_notas.services.EstudianteService;

import java.util.List;

@RestController
@RequestMapping("/api/docente")

public class DocenteController {


    private final DocenteService docenteService;

    @Autowired
    public DocenteController(DocenteService docenteService) {
        this.docenteService = docenteService;
    }

    @GetMapping
    public List<Docente> obtenerTodosDocentes() {
        return docenteService.obtenerTodosDocentes();
    }

    @GetMapping("/{cedula_doc}")
    public Docente buscarDocentePorCedula(@PathVariable String cedula_doc) {
        return docenteService.buscarDocentePorCedula(cedula_doc);
    }

    @PostMapping
    public Docente agregarDocente(@RequestBody Docente docente) {
        return docenteService.agregarDocente(docente);
    }

    @PutMapping("/{cedula_doc}")
    public Docente actualizarDocente(@PathVariable String cedula_doc, @RequestBody Docente docente) {
        return docenteService.actualizarDocente(cedula_doc, docente);
    }

    @DeleteMapping("/{cedula_doc}")
    public void eliminarDocente(@PathVariable String cedula_doc) {
        docenteService.eliminarDocente(cedula_doc);
    }
}
