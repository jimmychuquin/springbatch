package sistema_notas.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import sistema_notas.entities.Materia;
import sistema_notas.entities.Modalidad;
import sistema_notas.services.MateriaService;
import sistema_notas.services.ModalidadService;

import java.util.List;

@RestController
@RequestMapping("/api/modalidad")

public class ModalidadController {

    private final ModalidadService modalidadService;

    @Autowired
    public ModalidadController(ModalidadService modalidadService) {
        this.modalidadService = modalidadService;
    }

    @GetMapping
    public List<Modalidad> obtenerTodaModalidad() {
        return modalidadService.obtenerTodaModalidad();
    }

    @GetMapping("/{codigo_mod}")
    public Modalidad buscarModalidadCodigo(@PathVariable Integer codigo_mod) {
        return modalidadService.buscarModalidadCodigo(codigo_mod);
    }

    @PostMapping
    public Modalidad agregarModalidad(@RequestBody Modalidad modalidad) {
        return modalidadService.agregarModalidad(modalidad);
    }

    @PutMapping("/{codigo_mod}")
    public Modalidad actualizarModalidad(@PathVariable Integer codigo_mod, @RequestBody Modalidad modalidad) {
        return modalidadService.actualizarModalidad(codigo_mod, modalidad);
    }

    @DeleteMapping("/{codigo_mod}")
    public void eliminarModalidad(@PathVariable Integer codigo_mod) {
        modalidadService.eliminarModalidad(codigo_mod);
    }

}
