package mintic.misiontic.ciclo3.controladores;

import java.util.List;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import mintic.misiontic.ciclo3.modelo.Usuario;
import mintic.misiontic.ciclo3.servicio.IUsuarioServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
@Slf4j
public class ControladorInicio {

    @Autowired
    IUsuarioServicio userServicio;

    // ── Listar ───────────────────────────────────────────────────────────────
    @GetMapping("/")
    public String inicio(Model modelo) {
        List<Usuario> listaUsuarios = userServicio.listarUsuarios();
        modelo.addAttribute("usuarios", listaUsuarios);
        log.info("Ejecutando el controlador Inicio MVC");
        return "index";
    }

    // ── Mostrar formulario agregar ────────────────────────────────────────────
    @GetMapping("/agregar")
    public String agregar(Usuario usuario) {
        return "modificar";
    }

    // ── Guardar (crear y editar) ──────────────────────────────────────────────
    @PostMapping("/guardar")
    public String guardar(@Valid Usuario usuario, Errors errores) {
        if (errores.hasErrors()) {
            return "modificar";
        }
        userServicio.guardar(usuario);
        return "redirect:/";
    }

    // ── Mostrar formulario editar ─────────────────────────────────────────────
    @GetMapping("/editar/{cedula}")
    public String editar(Usuario usuario, Model modelo) {
        usuario = userServicio.buscar(usuario);
        modelo.addAttribute("usuario", usuario);
        return "modificar";
    }

    // ── Eliminar ──────────────────────────────────────────────────────────────
    @GetMapping("/eliminar/{cedula}")
    public String eliminar(Usuario usuario) {
        userServicio.eliminar(usuario);
        return "redirect:/";
    }
}