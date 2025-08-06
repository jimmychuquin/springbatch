package sistema_notas.controllers.Bath;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import sistema_notas.models.DTO.Matriz_A_Bath_DTO;
import sistema_notas.models.DTO.Matriz_B_Bath_DTO;
import sistema_notas.services.Matriz_A_Bath_Service;
import sistema_notas.services.Matriz_B_Bath_Service;

import java.util.List;

@RestController
@RequestMapping("/api/matriz_B")
public class Matriz_B_Bath_Controller {

    private final Matriz_B_Bath_Service batchProcessorService;

    public Matriz_B_Bath_Controller(Matriz_B_Bath_Service batchProcessorService) {
        this.batchProcessorService = batchProcessorService;
    }
/*
    @PostMapping("/procesar-pruebas")
    public ResponseEntity<List<pruebaConfianzaDTO>> procesarTodasLasPruebas(@RequestBody List<String> cedulas) {
        List<pruebaConfianzaDTO> resultados = batchProcessorService.procesarTodas(cedulas);
        return ResponseEntity.ok(resultados);
    }*/
@PostMapping
public ResponseEntity<List<Matriz_B_Bath_DTO>> obtenerResultados(@RequestBody List<String> cedulas) {
    List<Matriz_B_Bath_DTO> resultados = batchProcessorService.procesarTodas(cedulas);
    return ResponseEntity.ok(resultados);
}
}