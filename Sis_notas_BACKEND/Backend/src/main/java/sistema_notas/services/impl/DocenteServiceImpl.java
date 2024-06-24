package sistema_notas.services.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import sistema_notas.entities.Docente;
import sistema_notas.entities.Estudiante;
import sistema_notas.repositories.DocenteRepository;
import sistema_notas.services.DocenteService;

import java.util.List;

@Service
public class DocenteServiceImpl implements DocenteService {


    @Autowired
    private DocenteRepository docenteRepository;

    @Override
    public List<Docente> obtenerTodosDocentes(){
        return docenteRepository.findAll();
    }

    @Override
    public Docente buscarDocentePorCedula(String cedula_doc){

        return docenteRepository.findById(cedula_doc).orElse(null);
    }

    @Override
    public Docente agregarDocente(Docente docente){
        return docenteRepository.save(docente);
    }

    @Override
    public Docente actualizarDocente(String cedula_doc,Docente docente){
        Docente docentebuscado = docenteRepository.findById(cedula_doc).orElse(null);
        if(docentebuscado!= null){
            docentebuscado.setNombre_doc(docente.getNombre_doc());
            docentebuscado.setApellido_doc(docente.getApellido_doc());
            docentebuscado.setCorreo_doc(docente.getCorreo_doc());
            return docenteRepository.save(docentebuscado);
        }
        return null;
    }

    @Override
    public void eliminarDocente(String cedula_doc){
        docenteRepository.deleteById(cedula_doc);
    }
}
