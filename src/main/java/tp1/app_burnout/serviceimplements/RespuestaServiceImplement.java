package tp1.app_burnout.serviceimplements;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tp1.app_burnout.entities.Respuesta;
import tp1.app_burnout.repositories.IRespuestaRepository;
import tp1.app_burnout.serviceinterfaces.IRespuestaService;

import java.util.List;
@Service
public class RespuestaServiceImplement implements IRespuestaService {
    @Autowired
    private IRespuestaRepository rptaR;

    @Override
    public List<Respuesta> list() {
        return rptaR.findAll();
    }

    @Override
    public void insert(Respuesta respuesta) {
        rptaR.save(respuesta);
    }

    @Override
    public void update(Respuesta respuesta) {
        rptaR.save(respuesta);
    }

    @Override
    public void delete(int idRespuesta) {
        rptaR.deleteById(idRespuesta);
    }
}
