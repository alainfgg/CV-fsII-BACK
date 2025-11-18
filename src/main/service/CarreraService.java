import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import jakarta.transaction.Transactional;
import com.demo.main.model.Carrera;
import com.demo.main.repository.CarreraRepository;

import java.util.List;

@Service
@Transactional

public class CarreraService {
    @Autowired
    private CarreraRepository carreraRepository;

    public List<Carrera> findAll(){
        return carreraRepository.findAll();
    }

    public Carrera guardarCarrera(Carrera carrera) {
        return carreraRepository.save(carrera);
    }
    public Carrera obtenerId(Long id) {
        return carreraRepository.findById(id).orElse(null);
    }

    public void eliminarCarrera(Long id) {
        carreraRepository.deleteById(id);
    }
    
}
