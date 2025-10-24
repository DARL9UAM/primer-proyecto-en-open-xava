package ni.edu.uam.UAM_app.modelo;

import java.time.LocalDate;
import javax.persistence.Column;

import javax.persistence.Entity;
import javax.persistence.Id;
import lombok.Getter;
import lombok.Setter;
import org.openxava.annotations.Required;

@Entity
@Getter
@Setter
public class Estudiante {
    @Id
    private String cif;
    @Column(name = "Nombres", length = 30, nullable = false)
    @Required(message = "Nombre no puede quedar vacio...")
    private String nombre;
    @Column(name = "Apellido", length = 30, nullable = false)
    @Required(message = "Apellido no puede quedar vacio...")
    private String apellido;
    LocalDate fechaNacimiento;
}
