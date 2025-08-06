package sistema_notas.services;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Service;
import sistema_notas.models.DTO.pruebaConfianzaDTO;
import sistema_notas.models.DTO.pruebaCooperDTO;

import java.util.List;

@Service
public class pCooperService {

    @PersistenceContext
    private EntityManager entityManager;
    public List<pruebaCooperDTO> procesar(List<String> cedulas) {
        List<pruebaCooperDTO> resultados = buscarPorCedulas(cedulas);
        return resultados;
    }

    public List<pruebaCooperDTO> buscarPorCedulas(List<String> cedulas) {
        if (cedulas == null || cedulas.isEmpty()) return List.of();
    StringBuilder sqlBuilder = new StringBuilder();
    sqlBuilder.append("""
        SELECT cedula, nombre, apellido, nota
        FROM notas.prueba_cooper
        WHERE cedula IN (
    """);

    for (int i = 0; i < cedulas.size(); i++) {
        sqlBuilder.append("'").append(cedulas.get(i)).append("'");
        if (i < cedulas.size() - 1) {
            sqlBuilder.append(", ");
        }
    }
    sqlBuilder.append(")");

    return entityManager.createNativeQuery(sqlBuilder.toString(), "CooperDTOMapping")
            .getResultList();
}
}
