package sistema_notas.services.impl;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import sistema_notas.models.entity.Estudiante;
import sistema_notas.repositories.EstudianteRepository;
import sistema_notas.services.EstudianteService;

import java.util.List;

@Service
public class EstudianteServiceImpl implements EstudianteService {

    @Autowired
    private EstudianteRepository estudianteRepository;

    @Override
    public List<Estudiante> obtenerTodosEstudiantes(){
        return estudianteRepository.findAll();
    }

    @Override
    public Estudiante buscarEstudiantePorCedula(String cedula_est){
        return estudianteRepository.findById(cedula_est).orElse(null);
    }

    @Override
    public Estudiante agregarEstudiante(Estudiante estudiante){
        return estudianteRepository.save(estudiante);
    }

    @Override
    public Estudiante actualizarEstudiante(String cedula_est,Estudiante estudiante){
    Estudiante estudiantebuscado = estudianteRepository.findById(cedula_est).orElse(null);
    if(estudiantebuscado!= null){
        estudiantebuscado.setNombre_est(estudiante.getNombre_est());
        estudiantebuscado.setApellido_est(estudiante.getApellido_est());
        estudiantebuscado.setCorreo_est(estudiante.getCorreo_est());
        return estudianteRepository.save(estudiantebuscado);
    }
    return null;
    }

    @Override
    public void eliminarEstudiante(String cedula_est){
    estudianteRepository.deleteById(cedula_est);
    }
}
