package mintic.misiontic.ciclo3.servicio;

import mintic.misiontic.ciclo3.modelo.Docente;
import java.util.List;

public interface IDocenteServicio {
    List<Docente> listarDocentes();
    void guardar(Docente docente);
    void eliminar(Docente docente);
    Docente buscar(Integer id);
}