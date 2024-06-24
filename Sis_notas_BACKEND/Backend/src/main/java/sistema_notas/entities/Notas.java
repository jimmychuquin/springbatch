package sistema_notas.entities;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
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
    @JsonManagedReference
    private Estudiante estudiante;

    @ManyToOne
    @JoinColumn(name = "codigo_mat", nullable = false)
    @JsonManagedReference
    private Materia materia;

    @ManyToOne
    @JoinColumn(name = "codigo_doc", nullable = false)
    @JsonManagedReference
    private Docente docente;

    @ManyToOne
    @JoinColumn(name = "codigo_mod", nullable = false)
    @JsonManagedReference
    private Modalidad modalidad;
}
