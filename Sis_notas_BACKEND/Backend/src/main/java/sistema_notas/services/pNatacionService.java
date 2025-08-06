package sistema_notas.services;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Service;
import sistema_notas.models.DTO.pruebaMedicaDTO;
import sistema_notas.models.DTO.pruebaNatacionDTO;

import java.util.List;

@Service
public class pNatacionService {

    @PersistenceContext
    private EntityManager entityManager;

    public List<pruebaNatacionDTO> procesar(List<String> cedulas) {
        List<pruebaNatacionDTO> resultados = buscarPorCedulas(cedulas);
        return resultados;
    }
    public List<pruebaNatacionDTO> buscarPorCedulas(List<String> cedulas) {
        if (cedulas == null || cedulas.isEmpty()) return List.of();
    StringBuilder sqlBuilder = new StringBuilder();
    sqlBuilder.append("""
        SELECT cedula, nombre, apellido, nota
        FROM notas.prueba_Natacion
        WHERE cedula IN (
    """);

    for (int i = 0; i < cedulas.size(); i++) {
        sqlBuilder.append("'").append(cedulas.get(i)).append("'");
        if (i < cedulas.size() - 1) {
            sqlBuilder.append(", ");
        }
    }
    sqlBuilder.append(")");

    return entityManager.createNativeQuery(sqlBuilder.toString(), "NatacionDTOMapping")
            .getResultList();
}
}
