package sistema_notas.services;

import sistema_notas.entities.Materia;
import sistema_notas.entities.Modalidad;

import java.util.List;

public interface ModalidadService {

    List<Modalidad> obtenerTodaModalidad();
    Modalidad buscarModalidadCodigo(Integer codigo_mod);
    Modalidad agregarModalidad(Modalidad modalidad);
    Modalidad actualizarModalidad(Integer codigo_mod,Modalidad modalidad);
    void eliminarModalidad(Integer codigo_mod);
}
