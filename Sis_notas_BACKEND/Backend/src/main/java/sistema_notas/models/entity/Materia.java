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
@Table(name = "materia")
@Data
public class Materia {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer codigo_mat;
    private String nombre_mat;
    private String descri_mat;

    @OneToMany(mappedBy = "materia")
    @JsonManagedReference(value = "materia-notas")
    private List<Notas> notas;
}
