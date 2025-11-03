package tp1.app_burnout.serviceinterfaces;

import tp1.app_burnout.entities.Respuesta;
import java.util.List;

public interface IRespuestaService {
    public List<Respuesta> list();
    public void insert(Respuesta respuesta);
    public void update(Respuesta respuesta);
    public void delete(int idRespuesta);
}
