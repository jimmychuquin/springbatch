package sistema_notas.models.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Table(name = "docente")

public class Docente {
    @Id
    private String cedula_doc;
    private String nombre_doc;
    private String apellido_doc;
    private String  correo_doc;

    //LA RELACION CON LA TABLA NOTAS
    @OneToMany(mappedBy = "docente")
    @JsonManagedReference(value = "docente-notas")
    private List<Notas> notas;

}
