package tp1.app_burnout.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "TipoUsuario")
public class TipoUsuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idTipoUsuario;

    @Column(name = "rol", nullable = false, length = 100)
    private String rol;


    public TipoUsuario() {}

    public TipoUsuario(int idTipoUsuario, String rol) {
        this.idTipoUsuario = idTipoUsuario;
        this.rol = rol;
    }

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
