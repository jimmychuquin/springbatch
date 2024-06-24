package sistema_notas.services;

import sistema_notas.entities.Docente;
import sistema_notas.entities.Estudiante;

import java.util.List;

public interface DocenteService {

    List<Docente> obtenerTodosDocentes();

    Docente buscarDocentePorCedula(String cedula_doc);
    Docente agregarDocente(Docente docente);
    Docente actualizarDocente(String cedul_doc, Docente docente);
    void eliminarDocente(String cedula_doc);
}
