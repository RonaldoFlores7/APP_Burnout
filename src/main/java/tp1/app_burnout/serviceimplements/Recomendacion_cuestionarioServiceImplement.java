package tp1.app_burnout.serviceimplements;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tp1.app_burnout.entities.Recomendacion_cuestionario;
import tp1.app_burnout.repositories.IRecomendacion_cuestionarioRepository;
import tp1.app_burnout.serviceinterfaces.IRecomendacion_cuestionarioService;

import java.util.List;
@Service
public class Recomendacion_cuestionarioServiceImplement implements IRecomendacion_cuestionarioService {
    @Autowired
    private IRecomendacion_cuestionarioRepository recueR;

    @Override
    public List<Recomendacion_cuestionario> list() {
        return recueR.findAll();
    }

    @Override
    public void insert(Recomendacion_cuestionario pregunta) {
        recueR.save(pregunta);
    }

    @Override
    public void update(Recomendacion_cuestionario pregunta) {
        recueR.save(pregunta);
    }

    @Override
    public void delete(int idRecomendacion_c) {
        recueR.deleteById(idRecomendacion_c);
    }
}
