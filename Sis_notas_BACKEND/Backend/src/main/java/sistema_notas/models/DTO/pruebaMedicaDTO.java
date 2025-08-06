package sistema_notas.models.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class pruebaMedicaDTO {
    private String cedula;
    private String nombre;
    private String apellido;
    private String resultado;
}
