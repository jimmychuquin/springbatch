package sistema_notas.controllers;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import sistema_notas.models.DTO.pruebaConfianzaDTO;
import sistema_notas.services.pConfianzaService;

import java.util.List;

@RestController
@RequestMapping("/api/prueba-confianza")


public class PruebaConfianzaController {
    private final pConfianzaService confianzaService;

    public PruebaConfianzaController(pConfianzaService confianzaService ){
        this.confianzaService=confianzaService;
    }

    @PostMapping
    public ResponseEntity<List<pruebaConfianzaDTO>> buscarPorCedulas(@RequestBody List<String> cedulas) {
        if (cedulas == null || cedulas.isEmpty()) {
            return ResponseEntity.badRequest().build();
        }

        List<pruebaConfianzaDTO> resultado = confianzaService.buscarPorCedulas(cedulas);

        if (resultado.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(resultado);
    }
}