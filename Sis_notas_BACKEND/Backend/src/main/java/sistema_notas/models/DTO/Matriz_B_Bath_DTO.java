package sistema_notas.models.DTO;

import lombok.Data;

@Data
public class Matriz_B_Bath_DTO {

    private String cedula;
    private pruebasFisicasDTO fisicasDTO;
    private pruebaMedicaDTO medicaDTO ;
    private pruebaNatacionDTO natacionDTO;
}
