package tp1.app_burnout.serviceimplements;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tp1.app_burnout.entities.Recomendacion;
import tp1.app_burnout.repositories.IRecomendacionRepository;
import tp1.app_burnout.serviceinterfaces.IRecomendacionService;

import java.util.List;
@Service
public class RecomendacionServiceImplement implements IRecomendacionService {
    @Autowired
    private IRecomendacionRepository recR;

    @Override
    public List<Recomendacion> list() {
        return recR.findAll();
    }

    @Override
    public void insert(Recomendacion recomendacion) {
        recR.save(recomendacion);
    }

    @Override
    public void update(Recomendacion recomendacion) {
        recR.save(recomendacion);
    }

    @Override
    public void delete(int idRecomendacion) {
        recR.deleteById(idRecomendacion);
    }
}
