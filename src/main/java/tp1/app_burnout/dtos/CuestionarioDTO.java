package tp1.app_burnout.dtos;

import jakarta.persistence.Column;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import tp1.app_burnout.entities.Usuario;

import java.time.LocalDate;

public class CuestionarioDTO {
    private int idCuestionario;
    private LocalDate fecha;
    private boolean resultado_ml;
    private Usuario usuario;

    public int getIdCuestionario() {
        return idCuestionario;
    }

    public void setIdCuestionario(int idCuestionario) {
        this.idCuestionario = idCuestionario;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public boolean isResultado_ml() {
        return resultado_ml;
    }

    public void setResultado_ml(boolean resultado_ml) {
        this.resultado_ml = resultado_ml;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }
}
