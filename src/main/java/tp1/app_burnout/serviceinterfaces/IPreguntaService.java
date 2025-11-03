package tp1.app_burnout.serviceinterfaces;

import tp1.app_burnout.entities.Pregunta;

import java.util.List;

public interface IPreguntaService {
    public List<Pregunta> list();
    public void insert(Pregunta pregunta);
    public void update(Pregunta pregunta);
    public void delete(int idPregunta);
}
