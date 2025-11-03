package tp1.app_burnout.serviceimplements;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tp1.app_burnout.entities.Usuario;
import tp1.app_burnout.repositories.IUsuarioRepository;
import tp1.app_burnout.serviceinterfaces.IUsuarioService;

import java.util.List;
@Service
public class UsuarioServiceImplement implements IUsuarioService {
    @Autowired
    private IUsuarioRepository usR;

    @Override
    public List<Usuario> list() {
        return usR.findAll();
    }

    @Override
    public void insert(Usuario usuario) {
        usR.save(usuario);
    }

    @Override
    public void update(Usuario usuario) {
        usR.save(usuario);
    }

    @Override
    public void delete(int idUsuario) {
        usR.deleteById(idUsuario);
    }
}
