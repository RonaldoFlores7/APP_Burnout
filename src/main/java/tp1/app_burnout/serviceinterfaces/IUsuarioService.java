package tp1.app_burnout.serviceinterfaces;

import tp1.app_burnout.entities.Usuario;

import java.util.List;

public interface IUsuarioService {
    public List<Usuario> list();
    public void insert(Usuario usuario);
    public void update(Usuario usuario);
    public void delete(int idUsuario);
}
