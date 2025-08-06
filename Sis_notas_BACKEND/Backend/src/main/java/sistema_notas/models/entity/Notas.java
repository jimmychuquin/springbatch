package sistema_notas.models.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "notas")
@Data
public class Notas {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer codigo_not;
    private Double primera_not;
    private Double segunda_not;
    private Double tercera_not;
    private Double promedio_not;


    @ManyToOne
    @JoinColumn(name = "codigo_est", nullable = false)
    @JsonBackReference(value = "estudiante-notas")
    private Estudiante estudiante;

    @ManyToOne
    @JoinColumn(name = "codigo_mat", nullable = false)
    @JsonBackReference(value = "materia-notas")
    private Materia materia;

    @ManyToOne
    @JoinColumn(name = "codigo_doc", nullable = false)
    @JsonBackReference(value = "docente-notas")
    private Docente docente;

    @ManyToOne
    @JoinColumn(name = "codigo_mod", nullable = false)
    @JsonBackReference(value = "modalidad-notas")
    private Modalidad modalidad;
}
