package tp1.app_burnout.serviceimplements;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tp1.app_burnout.entities.Cuestionario;
import tp1.app_burnout.repositories.ICuestionarioRepository;
import tp1.app_burnout.serviceinterfaces.ICuestionarioService;

import java.util.List;
@Service
public class CuestionarioServiceImplement implements ICuestionarioService {
    @Autowired
    private ICuestionarioRepository cuesR;

    @Override
    public List<Cuestionario> list() {
        return cuesR.findAll();
    }

    @Override
    public void insert(Cuestionario cuestionario) {
        cuesR.save(cuestionario);
    }

    @Override
    public void update(Cuestionario cuestionario) {
        cuesR.save(cuestionario);
    }

    @Override
    public void delete(int idCuestionario) {
        cuesR.deleteById(idCuestionario);
    }
}
