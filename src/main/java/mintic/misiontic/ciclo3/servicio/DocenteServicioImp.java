package mintic.misiontic.ciclo3.servicio;

import java.util.List;
import mintic.misiontic.ciclo3.dao.IDocenteCrud;
import mintic.misiontic.ciclo3.modelo.Docente;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DocenteServicioImp implements IDocenteServicio {

    @Autowired
    IDocenteCrud crudDocente;

    @Transactional(readOnly = true)
    @Override
    public List<Docente> listarDocentes() {
        return (List<Docente>) crudDocente.findAll();
    }

    @Transactional
    @Override
    public void guardar(Docente docente) {
        crudDocente.save(docente);
    }

    @Transactional
    @Override
    public void eliminar(Docente docente) {
        crudDocente.delete(docente);
    }

    @Transactional(readOnly = true)
    @Override
    public Docente buscar(Integer id) {
        return crudDocente.findById(id).orElse(null);
    }
}