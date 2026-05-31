package mintic.misiontic.ciclo3.dao;

import mintic.misiontic.ciclo3.modelo.Usuario;
import org.springframework.data.repository.CrudRepository;

public interface IUsuarioCrud extends CrudRepository<Usuario, String> {
}