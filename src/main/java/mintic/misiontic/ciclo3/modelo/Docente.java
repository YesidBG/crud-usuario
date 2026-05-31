package mintic.misiontic.ciclo3.modelo;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
@Entity
@Table(name = "docentes")
public class Docente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(min = 2, max = 100, message = "El nombre debe tener entre 2 y 100 caracteres")
    private String nombre;

    @NotBlank(message = "Los apellidos son obligatorios")
    @Size(min = 2, max = 100, message = "Los apellidos deben tener entre 2 y 100 caracteres")
    private String apellidos;

    @Email(message = "Debe ser un email válido")
    @NotBlank(message = "El email es obligatorio")
    private String email;

    @NotBlank(message = "El teléfono es obligatorio")
    private String telefono;

    private String blog;

    @NotBlank(message = "El título profesional es obligatorio")
    private String profesional;

    @NotBlank(message = "El escalafón es obligatorio")
    private String escalafon;

    @NotBlank(message = "El idioma es obligatorio")
    private String idioma;

    @Min(value = 0, message = "Los años no pueden ser negativos")
    @Max(value = 60, message = "Los años no pueden superar 60")
    @Column(name = "anios_experiencia")
    private Integer aniosExperiencia;

    @NotBlank(message = "El área de trabajo es obligatoria")
    @Column(name = "area_trabajo")
    private String areaTrabajo;
}