package sistema_notas.services;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Service;
import sistema_notas.models.DTO.pruebaMedicaDTO;
import sistema_notas.models.DTO.pruebasFisicasDTO;

import java.util.List;

@Service
public class pMedicaService {

    @PersistenceContext
    private EntityManager entityManager;

    public List<pruebaMedicaDTO> procesar(List<String> cedulas) {
        List<pruebaMedicaDTO> resultados = buscarPorCedulas(cedulas);
        return resultados;
    }
    public List<pruebaMedicaDTO> buscarPorCedulas(List<String> cedulas) {
        if (cedulas == null || cedulas.isEmpty()) return List.of();
    StringBuilder sqlBuilder = new StringBuilder();
    sqlBuilder.append("""
        SELECT cedula, nombre, apellido, resultado
        FROM notas.prueba_Medica
        WHERE cedula IN (
    """);

    for (int i = 0; i < cedulas.size(); i++) {
        sqlBuilder.append("'").append(cedulas.get(i)).append("'");
        if (i < cedulas.size() - 1) {
            sqlBuilder.append(", ");
        }
    }
    sqlBuilder.append(")");

    return entityManager.createNativeQuery(sqlBuilder.toString(), "MedicaDTOMapping")
            .getResultList();
}
}
