package mintic.misiontic.ciclo3.controladores;

import jakarta.validation.Valid;
import mintic.misiontic.ciclo3.modelo.Docente;
import mintic.misiontic.ciclo3.servicio.IDocenteServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/docentes")
public class ControladorDocente {

    @Autowired
    IDocenteServicio docenteServicio;

    private static final String[] ESCALAFONES = {
            "Instructor", "Asistente", "Asociado", "Titular", "Emérito"
    };
    private static final String[] IDIOMAS = {
            "Español", "Inglés", "Francés", "Alemán", "Portugués", "Mandarín", "Otro"
    };

    @GetMapping("/")
    public String listar(Model modelo) {
        List<Docente> listaDocentes = docenteServicio.listarDocentes();
        modelo.addAttribute("docentes", listaDocentes);
        return "docentes/index";
    }

    @GetMapping("/agregar")
    public String agregar(Model modelo) {
        modelo.addAttribute("docente", new Docente());
        modelo.addAttribute("escalafones", ESCALAFONES);
        modelo.addAttribute("idiomas", IDIOMAS);
        return "docentes/modificar";
    }

    @PostMapping("/guardar")
    public String guardar(@Valid Docente docente, Errors errores, Model modelo) {
        if (errores.hasErrors()) {
            modelo.addAttribute("escalafones", ESCALAFONES);
            modelo.addAttribute("idiomas", IDIOMAS);
            return "docentes/modificar";
        }
        docenteServicio.guardar(docente);
        return "redirect:/docentes/";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Integer id, Model modelo) {
        Docente docente = docenteServicio.buscar(id);
        if (docente == null) return "redirect:/docentes/";
        modelo.addAttribute("docente", docente);
        modelo.addAttribute("escalafones", ESCALAFONES);
        modelo.addAttribute("idiomas", IDIOMAS);
        return "docentes/modificar";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Integer id) {
        Docente docente = new Docente();
        docente.setId(id);
        docenteServicio.eliminar(docente);
        return "redirect:/docentes/";
    }
}