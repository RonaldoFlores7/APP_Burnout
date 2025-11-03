package tp1.app_burnout.entities;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "Cuestionario")
public class Cuestionario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idCuestionario;

    @Column (name = "fecha", nullable = false)
    private LocalDate fecha;

    private boolean resultado_ml;

    @ManyToOne
    @JoinColumn(name = "idUsuario", nullable = false)
    private Usuario usuario;

    public Cuestionario() {}

    public Cuestionario(int idCuestionario, boolean resultado_ml, LocalDate fecha, Usuario usuario) {
        this.idCuestionario = idCuestionario;
        this.resultado_ml = resultado_ml;
        this.fecha = fecha;
        this.usuario = usuario;
    }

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
