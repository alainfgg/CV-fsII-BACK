import jakarta.persistence.*;
import jakarta.annotation.Generated;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter

public class Carrera {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
 

    private Long id;

    private String nombre;
    private String universidad;
    private Date inicio;
    private Date fin;
    private String detalle;    
}
