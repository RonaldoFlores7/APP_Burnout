package tp1.app_burnout.serviceimplements;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tp1.app_burnout.entities.Pregunta;
import tp1.app_burnout.repositories.IPreguntaRepository;
import tp1.app_burnout.serviceinterfaces.IPreguntaService;

import java.util.List;
@Service
public class PreguntaServiceImplement implements IPreguntaService {
    @Autowired
    private IPreguntaRepository pregR;

    @Override
    public List<Pregunta> list() {
        return pregR.findAll();
    }

    @Override
    public void insert(Pregunta pregunta) {
        pregR.save(pregunta);
    }

    @Override
    public void update(Pregunta pregunta) {
        pregR.save(pregunta);
    }

    @Override
    public void delete(int idPregunta) {
        pregR.deleteById(idPregunta);
    }
}
