package sistema_notas.models.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;


@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Table(name = "estudiante")

public class Estudiante {
    @Id
    private String cedula_est;
    private String nombre_est;
    private String apellido_est;
    private String  correo_est;

    //LA RELACION CON LA TABLA NOTAS
    @OneToMany(mappedBy = "estudiante")
    @JsonManagedReference(value = "estudiante-notas")
    private List<Notas> notas;

}
