package sistema_notas.controllers;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import sistema_notas.models.DTO.pruebaCooperDTO;

import sistema_notas.services.pCooperService;

import java.util.List;

@RestController
@RequestMapping("/api/prueba-cooper")


public class PruebaCooperController {
    private final pCooperService pCooperService;

    public PruebaCooperController(pCooperService cooperService ){
        this.pCooperService=cooperService;
    }

    @PostMapping
    public ResponseEntity<List<pruebaCooperDTO>> buscarPorCedulas(@RequestBody List<String> cedulas) {
        if (cedulas == null || cedulas.isEmpty()) {
            return ResponseEntity.badRequest().build();
        }

        List<pruebaCooperDTO> resultado = pCooperService.buscarPorCedulas(cedulas);

        if (resultado.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(resultado);
    }
}