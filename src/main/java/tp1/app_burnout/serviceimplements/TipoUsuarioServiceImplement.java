package tp1.app_burnout.serviceimplements;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tp1.app_burnout.entities.TipoUsuario;
import tp1.app_burnout.repositories.ITipoUsuarioRepository;
import tp1.app_burnout.serviceinterfaces.ITipoUsuarioService;

import java.util.List;
@Service
public class TipoUsuarioServiceImplement implements ITipoUsuarioService {
    @Autowired
    private ITipoUsuarioRepository tuR;

    @Override
    public List<TipoUsuario> list() {
        return tuR.findAll();
    }

    @Override
    public void insert(TipoUsuario tipoUsuario) {
        tuR.save(tipoUsuario);
    }

    @Override
    public void update(TipoUsuario tipoUsuario) {
        tuR.save(tipoUsuario);
    }

    @Override
    public void delete(int idTipoUsuario) {
        tuR.deleteById(idTipoUsuario);
    }
}
