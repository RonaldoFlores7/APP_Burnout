package tp1.app_burnout.serviceinterfaces;

import tp1.app_burnout.entities.Cuestionario;

import java.util.List;

public interface ICuestionarioService {
    public List<Cuestionario> list();
    public void insert(Cuestionario cuestionario);
    public void update(Cuestionario cuestionario);
    public void delete(int idCuestionario);
}
