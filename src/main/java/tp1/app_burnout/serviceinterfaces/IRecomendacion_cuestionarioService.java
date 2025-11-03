package tp1.app_burnout.serviceinterfaces;

import tp1.app_burnout.entities.Recomendacion_cuestionario;
import java.util.List;

public interface IRecomendacion_cuestionarioService {
    public List<Recomendacion_cuestionario> list();
    public void insert(Recomendacion_cuestionario pregunta);
    public void update(Recomendacion_cuestionario pregunta);
    public void delete(int idRecomendacion_c);
}
