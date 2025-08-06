package sistema_notas.models.entity;

import jakarta.persistence.*;
import sistema_notas.models.DTO.pruebaConfianzaDTO;
import sistema_notas.models.DTO.pruebasFisicasDTO;

@SqlResultSetMapping(
        name="FisicaDTOMapping",
        classes =@ConstructorResult(
                targetClass = pruebasFisicasDTO.class,
        columns = {
                @ColumnResult(name = "cedula", type = String.class),
                @ColumnResult(name = "nombre", type = String.class),
                @ColumnResult(name = "apellido", type = String.class),
                @ColumnResult(name = "prueba_fisica", type = String.class)

        }
)
)


@Entity
public class pFisica {
        @Id
        private Long id;


}
