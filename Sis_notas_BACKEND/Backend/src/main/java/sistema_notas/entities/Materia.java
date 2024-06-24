package sistema_notas.entities;

import com.fasterxml.jackson.annotation.JsonBackReference;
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
    @JsonBackReference
    private List<Notas> notas;
}
