package mintic.misiontic.ciclo3.servicio;

import mintic.misiontic.ciclo3.modelo.Usuario;
import java.util.List;

public interface IUsuarioServicio {
    List<Usuario> listarUsuarios();
    void guardar(Usuario usuario);
    void eliminar(Usuario usuario);
    Usuario buscar(Usuario usuario);
}