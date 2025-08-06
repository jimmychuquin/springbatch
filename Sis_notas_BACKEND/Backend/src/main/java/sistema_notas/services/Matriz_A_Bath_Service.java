package sistema_notas.services;

import org.springframework.stereotype.Service;
import sistema_notas.models.DTO.Matriz_A_Bath_DTO;
import sistema_notas.models.DTO.pruebaConfianzaDTO;
import sistema_notas.models.DTO.pruebaCooperDTO;

import java.util.ArrayList;
import java.util.List;

@Service
public class Matriz_A_Bath_Service {

    private final pConfianzaService pConfianzaService;

    private final pCooperService pCooperService;
    /*
    private final pFisicaService pFisicaService;
    private final pMedicaService pMedicaService;
    private final pNatacionService pNatacionService;
*/
    private static final int BATCH_SIZE = 50;

    public Matriz_A_Bath_Service(
            pConfianzaService pConfianzaService,
            pCooperService pCooperService
            /*
            pFisicaService pFisicaService,
            pMedicaService pMedicaService,
            pNatacionService pNatacionService*/
    ) {
        this.pConfianzaService = pConfianzaService;

        this.pCooperService = pCooperService;
        /*
        this.pFisicaService = pFisicaService;
        this.pMedicaService = pMedicaService;
        this.pNatacionService = pNatacionService;*/
    }
/*
    public List<pruebaConfianzaDTO> procesarTodas(List<String> cedulas) {

        List<pruebaConfianzaDTO> resultadosTotales = new ArrayList<>();

        for (int i = 0; i < cedulas.size(); i += BATCH_SIZE) {
            int fin = Math.min(i + BATCH_SIZE, cedulas.size());
            List<String> bloque = cedulas.subList(i, fin);

            System.out.println("🔹 Procesando bloque de cédulas: " + bloque);
            List<pruebaConfianzaDTO> resultados = pConfianzaService.procesar(bloque);
            resultadosTotales.addAll(resultados);
        }

        return resultadosTotales;
    }*/
public List<Matriz_A_Bath_DTO> procesarTodas(List<String> cedulas) {
    List<Matriz_A_Bath_DTO> resultadosTotales = new ArrayList<>();

    for (int i = 0; i < cedulas.size(); i += BATCH_SIZE) {
        int fin = Math.min(i + BATCH_SIZE, cedulas.size());
        List<String> bloque = cedulas.subList(i, fin);

        System.out.println("🔹 Procesando bloque de cédulas: " + bloque);

        List<pruebaConfianzaDTO> confianzaList = pConfianzaService.procesar(bloque);
        List<pruebaCooperDTO> cooperList = pCooperService.procesar(bloque);

        for (String cedula : bloque) {
            Matriz_A_Bath_DTO resultado = new Matriz_A_Bath_DTO();
            resultado.setCedula(cedula);

            // Buscar resultados por cédula en cada lista
            confianzaList.stream()
                    .filter(c -> c.getCedula().equals(cedula))
                    .findFirst()
                    .ifPresent(resultado::setConfianza);

            cooperList.stream()
                    .filter(c -> c.getCedula().equals(cedula))
                    .findFirst()
                    .ifPresent(resultado::setCooper);

            resultadosTotales.add(resultado);
        }
    }

    return resultadosTotales;
}
}



