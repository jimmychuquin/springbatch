package sistema_notas.controllers;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import sistema_notas.models.DTO.pruebasFisicasDTO;
import sistema_notas.services.pFisicaService;

import java.util.List;

@RestController
@RequestMapping("/api/prueba-Fisica")


public class PruebaFisicaController {
    private final pFisicaService FisicaService;

    public PruebaFisicaController(pFisicaService FisicaService ){
        this.FisicaService=FisicaService;
    }

    @PostMapping
    public ResponseEntity<List<pruebasFisicasDTO>> buscarPorCedulas(@RequestBody List<String> cedulas) {
        if (cedulas == null || cedulas.isEmpty()) {
            return ResponseEntity.badRequest().build();
        }

        List<pruebasFisicasDTO> resultado = FisicaService.buscarPorCedulas(cedulas);

        if (resultado.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(resultado);
    }
}