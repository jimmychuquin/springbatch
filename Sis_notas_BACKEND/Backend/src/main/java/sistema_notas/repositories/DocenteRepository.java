package sistema_notas.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import sistema_notas.models.entity.Docente;


@Repository
public interface DocenteRepository extends JpaRepository<Docente, String> {
}
