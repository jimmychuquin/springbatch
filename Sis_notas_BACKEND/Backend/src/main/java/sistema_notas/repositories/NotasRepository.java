package sistema_notas.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import sistema_notas.models.entity.Notas;
import java.util.Optional;


@Repository
public interface NotasRepository  extends JpaRepository<Notas, Integer> {
//CONSULTA SQL
@Query("SELECT n.codigo_not, e.nombre_est, e.apellido_est, n.primera_not, n.segunda_not, n.tercera_not, m.nombre_mod " +
        "FROM Notas n " +
        "JOIN n.estudiante e " +
        "JOIN n.modalidad m " +
        "WHERE n.codigo_not = :codigoNot")
Optional<Object[]> findCustomInfoByCodigoNot(Integer codigoNot);

}
