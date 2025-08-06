package sistema_notas.services;

import sistema_notas.models.entity.Estudiante;

import java.util.List;

public interface EstudianteService {

    List<Estudiante> obtenerTodosEstudiantes();

    Estudiante buscarEstudiantePorCedula(String cedula_est);
    Estudiante agregarEstudiante(Estudiante estudiante);
    Estudiante actualizarEstudiante(String cedul_est,Estudiante estudiante);
    void eliminarEstudiante(String cedula_est);

}
