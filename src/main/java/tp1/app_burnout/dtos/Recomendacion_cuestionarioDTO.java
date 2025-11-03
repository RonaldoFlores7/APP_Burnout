package tp1.app_burnout.dtos;

import tp1.app_burnout.entities.Cuestionario;
import tp1.app_burnout.entities.Recomendacion;

public class Recomendacion_cuestionarioDTO {
    private int idRecomendacion_c;
    private Recomendacion recomendacion;
    private Cuestionario cuestionario;

    public int getIdRecomendacion_c() {
        return idRecomendacion_c;
    }

    public void setIdRecomendacion_c(int idRecomendacion_c) {
        this.idRecomendacion_c = idRecomendacion_c;
    }

    public Recomendacion getRecomendacion() {
        return recomendacion;
    }

    public void setRecomendacion(Recomendacion recomendacion) {
        this.recomendacion = recomendacion;
    }

    public Cuestionario getCuestionario() {
        return cuestionario;
    }

    public void setCuestionario(Cuestionario cuestionario) {
        this.cuestionario = cuestionario;
    }
}
