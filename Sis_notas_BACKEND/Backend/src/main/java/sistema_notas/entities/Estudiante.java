package sistema_notas.entities;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.boot.autoconfigure.web.WebProperties;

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
    @JsonBackReference
    private List<Notas> notas;

}
