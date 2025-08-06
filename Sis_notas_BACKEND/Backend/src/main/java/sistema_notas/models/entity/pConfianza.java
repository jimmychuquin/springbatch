package sistema_notas.models.entity;

import jakarta.persistence.*;
import sistema_notas.models.DTO.pruebaConfianzaDTO;

@SqlResultSetMapping(
        name="ConfianzaDTOMapping",
        classes =@ConstructorResult(
                targetClass = pruebaConfianzaDTO.class,
        columns = {
                @ColumnResult(name = "cedula", type = String.class),
                @ColumnResult(name = "nombre", type = String.class),
                @ColumnResult(name = "apellido", type = String.class),
                @ColumnResult(name = "prueba_confianza", type = String.class)

        }
)
)


@Entity
public class pConfianza {
        @Id
        private Long id;


}
