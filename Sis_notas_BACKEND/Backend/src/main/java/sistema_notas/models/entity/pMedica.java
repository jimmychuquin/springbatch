package sistema_notas.models.entity;

import jakarta.persistence.*;
import sistema_notas.models.DTO.pruebaConfianzaDTO;
import sistema_notas.models.DTO.pruebaMedicaDTO;

@SqlResultSetMapping(
        name="MedicaDTOMapping",
        classes =@ConstructorResult(
                targetClass = pruebaMedicaDTO.class,
        columns = {
                @ColumnResult(name = "cedula", type = String.class),
                @ColumnResult(name = "nombre", type = String.class),
                @ColumnResult(name = "apellido", type = String.class),
                @ColumnResult(name = "resultado", type = String.class)

        }
)
)


@Entity
public class pMedica {
        @Id
        private Long id;


}
