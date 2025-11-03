package tp1.app_burnout.entities;

import jakarta.persistence.*;


import java.util.List;

@Entity
@Table(name = "Recomendacion_cuestionario")
public class Recomendacion_cuestionario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idRecomendacion_c;

    @ManyToOne
    @JoinColumn(name = "idRecomendacion", nullable = false)
    private Recomendacion recomendacion;

    @ManyToOne
    @JoinColumn(name = "idCuestionario", nullable = false)
    private Cuestionario cuestionario;

    public Recomendacion_cuestionario() {}

    public Recomendacion_cuestionario(int idRecomendacion_c, Recomendacion recomendacion, Cuestionario cuestionario) {
        this.idRecomendacion_c = idRecomendacion_c;
        this.recomendacion = recomendacion;
        this.cuestionario = cuestionario;
    }

    public int getIdRecomendacion_c() {
        return idRecomendacion_c;
    }

    public void setIdRecomendacion_c(int idRecomendacion_c) {
        this.idRecomendacion_c = idRecomendacion_c;
    }

    public Cuestionario getCuestionario() {
        return cuestionario;
    }

    public void setCuestionario(Cuestionario cuestionario) {
        this.cuestionario = cuestionario;
    }

    public Recomendacion getRecomendacion() {
        return recomendacion;
    }

    public void setRecomendacion(Recomendacion recomendacion) {
        this.recomendacion = recomendacion;
    }
}
