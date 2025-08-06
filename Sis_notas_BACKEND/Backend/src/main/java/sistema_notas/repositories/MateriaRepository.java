package sistema_notas.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import sistema_notas.models.entity.Materia;

@Repository
public interface MateriaRepository extends JpaRepository<Materia, Integer> {
}
