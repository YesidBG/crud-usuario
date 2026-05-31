package mintic.misiontic.ciclo3.dao;

import mintic.misiontic.ciclo3.modelo.Docente;
import org.springframework.data.repository.CrudRepository;
import java.util.Optional;

public interface IDocenteCrud extends CrudRepository<Docente, Integer> {
    Optional<Docente> findByEmail(String email);
}