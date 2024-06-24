package sistema_notas.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sistema_notas.entities.Modalidad;
import sistema_notas.entities.Notas;
import sistema_notas.services.ModalidadService;
import sistema_notas.services.NotasService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/notas")
public class NotasController {


    private final NotasService notasService;

    @Autowired
    public NotasController(NotasService notasService) {
        this.notasService = notasService;
    }

    @GetMapping
    public List<Notas> obtenerTodaNotas() {
        return notasService.obtenerTodaNotas();
    }

    @GetMapping("/{codigo_not}")
    public Notas buscarNotasCodigo(@PathVariable Integer codigo_not) {
        return notasService.buscarNotasCodigo(codigo_not);
    }

    @PostMapping
    public Notas agregarNotas(@RequestBody Notas notas) {
        return notasService.agregarNotas(notas);
    }

    @PutMapping("/{codigo_not}")
    public Notas actualizarNotas(@PathVariable Integer codigo_not, @RequestBody Notas notas) {
        return notasService.actualizarNotas(codigo_not, notas);
    }

    @DeleteMapping("/{codigo_not}")
    public void eliminarNota(@PathVariable Integer codigo_not) {
        notasService.eliminarNotas(codigo_not);
    }


    @GetMapping("/{codigo_not}/informacion-personalizada")
    public ResponseEntity<Object[]> obtenerInformacionPersonalizadaPorCodigoNot(@PathVariable Integer codigo_not) {
        Optional<Object[]> result = notasService.buscarInformacionPersonalizadaPorCodigoNot(codigo_not);

        if (result.isPresent()) {
            return ResponseEntity.ok(result.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}


