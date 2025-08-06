package sistema_notas.services;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Service;
import sistema_notas.models.DTO.pruebaConfianzaDTO;

import java.util.List;

@Service
public class pConfianzaService {

    @PersistenceContext
    private EntityManager entityManager;


    public List<pruebaConfianzaDTO> procesar(List<String> cedulas) {
        List<pruebaConfianzaDTO> resultados = buscarPorCedulas(cedulas);

      //  resultados.forEach(r -> {
      //      System.out.println("Cedula: " + r.getCedula() + " -> Confianza: " + r.getPruebaConfianza());
      //  });

        return resultados;
    }

    public List<pruebaConfianzaDTO> buscarPorCedulas(List<String> cedulas) {
        if (cedulas == null || cedulas.isEmpty()) return List.of();

        StringBuilder sqlBuilder = new StringBuilder();
        sqlBuilder.append("""
            SELECT cedula, nombre, apellido, prueba_confianza
            FROM notas.prueba_confianza
            WHERE cedula IN (
        """);

        for (int i = 0; i < cedulas.size(); i++) {
            sqlBuilder.append("'").append(cedulas.get(i)).append("'");
            if (i < cedulas.size() - 1) {
                sqlBuilder.append(", ");
            }
        }
        sqlBuilder.append(")");

        return entityManager.createNativeQuery(sqlBuilder.toString(), "ConfianzaDTOMapping")
                .getResultList();
    }
}
