package sistema_notas.services.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import sistema_notas.models.entity.Materia;
import sistema_notas.repositories.MateriaRepository;
import sistema_notas.services.MateriaService;

import java.util.List;

@Service
public class MateriaServiceImpl implements MateriaService {

    @Autowired
    private MateriaRepository materiaRepository;


    @Override
    public List<Materia> obtenerTodaMateria(){
        return materiaRepository.findAll();
    }

    @Override
    public Materia buscarMateriaCodigo(Integer codigo_mat){
        return materiaRepository.findById(codigo_mat).orElse(null);
    }

    @Override
    public Materia agregarMateria(Materia materia){
        return materiaRepository.save(materia);
    }

    @Override
    public Materia actualizarMateria(Integer codigo_mat,Materia materia){
        Materia materiabuscada = materiaRepository.findById(codigo_mat).orElse(null);
        if(materiabuscada!=null){
            materiabuscada.setNombre_mat(materia.getNombre_mat());
            materiabuscada.setDescri_mat(materia.getDescri_mat());
            return materiaRepository.save(materiabuscada);
        }
        return null;
    }

    @Override
    public void eliminarMateria(Integer codigo_mat){
         materiaRepository.deleteById(codigo_mat);
    }

}
