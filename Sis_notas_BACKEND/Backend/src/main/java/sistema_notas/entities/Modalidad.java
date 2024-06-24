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
@Data
@Table(name = "modalidad")

public class Modalidad {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer codigo_mod;
    private String nombre_mod;
    private String descr_mod;

    @OneToMany(mappedBy = "modalidad")
    @JsonBackReference
    private List<Notas> notas;
}
