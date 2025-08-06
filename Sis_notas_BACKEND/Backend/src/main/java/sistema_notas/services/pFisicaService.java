package sistema_notas.services;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Service;
import sistema_notas.models.DTO.pruebaCooperDTO;
import sistema_notas.models.DTO.pruebasFisicasDTO;


import java.util.List;

@Service
public class pFisicaService {

    @PersistenceContext
    private EntityManager entityManager;

    public List<pruebasFisicasDTO> procesar(List<String> cedulas) {
        List<pruebasFisicasDTO> resultados = buscarPorCedulas(cedulas);
        return resultados;
    }
    public List<pruebasFisicasDTO> buscarPorCedulas(List<String> cedulas) {
        if (cedulas == null || cedulas.isEmpty()) return List.of();
    StringBuilder sqlBuilder = new StringBuilder();
    sqlBuilder.append("""
        SELECT cedula, nombre, apellido, prueba_fisica
        FROM notas.pruebas_Fisicas
        WHERE cedula IN (
    """);

    for (int i = 0; i < cedulas.size(); i++) {
        sqlBuilder.append("'").append(cedulas.get(i)).append("'");
        if (i < cedulas.size() - 1) {
            sqlBuilder.append(", ");
        }
    }
    sqlBuilder.append(")");

    return entityManager.createNativeQuery(sqlBuilder.toString(), "FisicaDTOMapping")
            .getResultList();
}
}
