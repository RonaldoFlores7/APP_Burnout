package tp1.app_burnout.serviceinterfaces;

import tp1.app_burnout.entities.TipoUsuario;

import java.util.List;

public interface ITipoUsuarioService {
    public List<TipoUsuario> list();
    public void insert(TipoUsuario tipoUsuario);
    public void update(TipoUsuario tipoUsuario);
    public void delete(int idTipoUsuario);
}
