package sistema_notas.models.DTO;

import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class pruebaConfianzaDTO {
    private String cedula;
    private String nombre;
    private String apellido;
    private String pruebaConfianza;
}
