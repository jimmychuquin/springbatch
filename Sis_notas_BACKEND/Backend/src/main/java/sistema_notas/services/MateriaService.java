package sistema_notas.services;

import sistema_notas.models.entity.Materia;

import java.util.List;

public interface MateriaService {
    List<Materia>obtenerTodaMateria();
    Materia buscarMateriaCodigo(Integer codigo_mat);
    Materia agregarMateria(Materia materia);
    Materia actualizarMateria(Integer codigo_mat,Materia materia);
    void eliminarMateria(Integer codigo_mat);
}
