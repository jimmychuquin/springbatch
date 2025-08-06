package sistema_notas.services;

import org.springframework.stereotype.Service;
import sistema_notas.models.DTO.*;

import java.util.ArrayList;
import java.util.List;

@Service
public class Matriz_B_Bath_Service {



    private final pFisicaService pFisicaService;
    private final pMedicaService pMedicaService;
    private final pNatacionService pNatacionService;

    private static final int BATCH_SIZE = 2;

    public Matriz_B_Bath_Service(

            pFisicaService pFisicaService,
            pMedicaService pMedicaService,
            pNatacionService pNatacionService
    ) {

        this.pFisicaService = pFisicaService;
        this.pMedicaService = pMedicaService;
        this.pNatacionService = pNatacionService;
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
public List<Matriz_B_Bath_DTO> procesarTodas(List<String> cedulas) {
    List<Matriz_B_Bath_DTO> resultadosTotales = new ArrayList<>();

    for (int i = 0; i < cedulas.size(); i += BATCH_SIZE) {
        int fin = Math.min(i + BATCH_SIZE, cedulas.size());
        List<String> bloque = cedulas.subList(i, fin);

        System.out.println("🔹 Procesando bloque de cédulas: " + bloque);

        List<pruebasFisicasDTO> fisicaList = pFisicaService .procesar(bloque);
        List<pruebaMedicaDTO> medicaList = pMedicaService.procesar(bloque);
        List<pruebaNatacionDTO> natacionList = pNatacionService.procesar(bloque);




        for (String cedula : bloque) {
            Matriz_B_Bath_DTO resultado = new Matriz_B_Bath_DTO();
            resultado.setCedula(cedula);

            // Buscar resultados por cédula en cada lista
            fisicaList.stream()
                    .filter(c -> c.getCedula().equals(cedula))
                    .findFirst()
                    .ifPresent(resultado::setFisicasDTO);

            medicaList.stream()
                    .filter(c -> c.getCedula().equals(cedula))
                    .findFirst()
                    .ifPresent(resultado::setMedicaDTO);

            natacionList.stream()
                    .filter(c -> c.getCedula().equals(cedula))
                    .findFirst()
                    .ifPresent(resultado::setNatacionDTO);

            resultadosTotales.add(resultado);
        }
    }

    return resultadosTotales;
}
}



