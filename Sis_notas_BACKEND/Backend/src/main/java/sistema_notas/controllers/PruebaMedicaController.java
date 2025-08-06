package sistema_notas.controllers;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import sistema_notas.models.DTO.pruebaMedicaDTO;
import sistema_notas.services.pMedicaService;

import java.util.List;

@RestController
@RequestMapping("/api/prueba-Medica")


public class PruebaMedicaController {
    private final pMedicaService MedicaService;

    public PruebaMedicaController(pMedicaService MedicaService ){
        this.MedicaService=MedicaService;
    }

    @PostMapping
    public ResponseEntity<List<pruebaMedicaDTO>> buscarPorCedulas(@RequestBody List<String> cedulas) {
        if (cedulas == null || cedulas.isEmpty()) {
            return ResponseEntity.badRequest().build();
        }

        List<pruebaMedicaDTO> resultado = MedicaService.buscarPorCedulas(cedulas);

        if (resultado.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(resultado);
    }
}