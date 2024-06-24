package sistema_notas.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import sistema_notas.entities.Estudiante;

@Repository
public interface EstudianteRepository extends JpaRepository<Estudiante,String  > {
}
