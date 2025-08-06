package sistema_notas.services;

import sistema_notas.models.entity.Notas;

import java.util.List;
import java.util.Optional;

public interface NotasService {
    List<Notas> obtenerTodaNotas();
    Notas buscarNotasCodigo(Integer codigo_not);
    Notas agregarNotas(Notas notas);
    Notas actualizarNotas(Integer codigo_not,Notas notas);
    void eliminarNotas(Integer codigo_not);
    Optional<Object[]> buscarInformacionPersonalizadaPorCodigoNot(Integer codigoNot);
}

