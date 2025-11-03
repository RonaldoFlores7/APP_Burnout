package tp1.app_burnout.dtos;

import tp1.app_burnout.entities.Usuario;

public class TipoUsuarioDTO {
    private int idTipoUsuario;
    private String rol;

    public int getIdTipoUsuario() {
        return idTipoUsuario;
    }

    public void setIdTipoUsuario(int idTipoUsuario) {
        this.idTipoUsuario = idTipoUsuario;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }
}
