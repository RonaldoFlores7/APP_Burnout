package tp1.app_burnout.serviceinterfaces;

import tp1.app_burnout.entities.Recomendacion;

import java.util.List;

public interface IRecomendacionService {
    public List<Recomendacion> list();
    public void insert(Recomendacion recomendacion);
    public void update(Recomendacion recomendacion);
    public void delete(int idRecomendacion);
}
