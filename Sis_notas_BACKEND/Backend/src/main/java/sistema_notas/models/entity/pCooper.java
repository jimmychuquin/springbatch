package sistema_notas.models.entity;


import jakarta.persistence.*;
import sistema_notas.models.DTO.pruebaConfianzaDTO;
import sistema_notas.models.DTO.pruebaCooperDTO;

@SqlResultSetMapping(
        name="CooperDTOMapping",
        classes =@ConstructorResult(
                targetClass = pruebaCooperDTO.class,
                columns = {
                        @ColumnResult(name = "cedula", type = String.class),
                        @ColumnResult(name = "nombre", type = String.class),
                        @ColumnResult(name = "apellido", type = String.class),
                        @ColumnResult(name = "nota", type = String.class)

                }
        )
)


@Entity
public class pCooper {
    @Id
    private Long id;

}
