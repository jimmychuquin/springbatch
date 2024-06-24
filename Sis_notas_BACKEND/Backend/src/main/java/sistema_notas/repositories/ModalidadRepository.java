package sistema_notas.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import sistema_notas.entities.Modalidad;

@Repository
public interface ModalidadRepository extends JpaRepository<Modalidad, Integer> {
}
