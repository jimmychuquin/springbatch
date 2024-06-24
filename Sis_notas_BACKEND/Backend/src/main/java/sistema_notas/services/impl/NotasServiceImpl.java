package sistema_notas.services.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import sistema_notas.entities.Modalidad;
import sistema_notas.entities.Notas;
import sistema_notas.repositories.ModalidadRepository;
import sistema_notas.repositories.NotasRepository;
import sistema_notas.services.NotasService;

import java.util.List;
import java.util.Optional;

@Service
public class NotasServiceImpl implements NotasService {

    @Autowired
    private NotasRepository notasRepository;


    @Override
    public List<Notas> obtenerTodaNotas(){
        return notasRepository.findAll();
    }

    @Override
    public Notas buscarNotasCodigo(Integer codigo_not){
        return notasRepository.findById(codigo_not).orElse(null);
    }

    @Override
    public Notas agregarNotas(Notas notas){
        return notasRepository.save(notas);
    }

    @Override
    public Notas actualizarNotas(Integer codigo_not,Notas notas){
        Notas notasbuscada = notasRepository.findById(codigo_not).orElse(null);
        if(notasbuscada!=null){
            notasbuscada.setPrimera_not(notas.getPrimera_not());
            notasbuscada.setSegunda_not(notas.getSegunda_not());
            notasbuscada.setTercera_not(notas.getTercera_not());


            // Aquí se setean las entidades relacionadas, no los códigos
            notasbuscada.setEstudiante(notas.getEstudiante());
            notasbuscada.setDocente(notas.getDocente());
            notasbuscada.setMateria(notas.getMateria());
            notasbuscada.setModalidad(notas.getModalidad());

            return notasRepository.save(notasbuscada);
        }
        return null;
    }

    @Override
    public void eliminarNotas(Integer codigo_not){
        notasRepository.deleteById(codigo_not);
    }

    @Override
    public Optional<Object[]> buscarInformacionPersonalizadaPorCodigoNot(Integer codigoNot) {
        return notasRepository.findCustomInfoByCodigoNot(codigoNot);

}
}
