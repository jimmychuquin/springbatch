package sistema_notas.services.impl;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;
import sistema_notas.models.entity.Modalidad;

import sistema_notas.repositories.ModalidadRepository;
import sistema_notas.services.ModalidadService;

import java.util.List;
@Service

public class ModalidadServiceImpl implements ModalidadService {

    @Autowired
    private ModalidadRepository modalidadRepository;


    @Override
    public List<Modalidad> obtenerTodaModalidad(){
        return modalidadRepository.findAll();
    }

    @Override
    public Modalidad buscarModalidadCodigo(Integer codigo_mod){
        return modalidadRepository.findById(codigo_mod).orElse(null);
    }

    @Override
    public Modalidad agregarModalidad(Modalidad modalidad){
        return modalidadRepository.save(modalidad);
    }

    @Override
    public Modalidad actualizarModalidad(Integer codigo_mod ,Modalidad modalidad){
        Modalidad modalidadbuscada = modalidadRepository.findById(codigo_mod).orElse(null);
        if(modalidadbuscada!=null){
            modalidadbuscada.setNombre_mod(modalidad.getNombre_mod());
            modalidadbuscada.setDescr_mod(modalidad.getDescr_mod());
            return modalidadRepository.save(modalidadbuscada);
        }
        return null;
    }

    @Override
    public void eliminarModalidad(Integer codigo_mod){
        modalidadRepository.deleteById(codigo_mod);
    }
}
