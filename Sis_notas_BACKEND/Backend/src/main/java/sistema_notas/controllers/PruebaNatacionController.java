package sistema_notas.controllers;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import sistema_notas.models.DTO.pruebaNatacionDTO;
import sistema_notas.services.pNatacionService;

import java.util.List;

@RestController
@RequestMapping("/api/prueba-Natacion")


public class PruebaNatacionController {
    private final pNatacionService NatacionService;

    public PruebaNatacionController(pNatacionService NatacionService ){
        this.NatacionService=NatacionService;
    }

    @PostMapping
    public ResponseEntity<List<pruebaNatacionDTO>> buscarPorCedulas(@RequestBody List<String> cedulas) {
        if (cedulas == null || cedulas.isEmpty()) {
            return ResponseEntity.badRequest().build();
        }

        List<pruebaNatacionDTO> resultado = NatacionService.buscarPorCedulas(cedulas);

        if (resultado.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(resultado);
    }
}