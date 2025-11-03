package tp1.app_burnout.dtos;

import jakarta.persistence.Column;

public class RecomendacionDTO {
    private int idRecomendacion;
    private String titulo;
    private String descripcion;
    private int aplicable_resultado;

    public int getIdRecomendacion() {
        return idRecomendacion;
    }

    public void setIdRecomendacion(int idRecomendacion) {
        this.idRecomendacion = idRecomendacion;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getAplicable_resultado() {
        return aplicable_resultado;
    }

    public void setAplicable_resultado(int aplicable_resultado) {
        this.aplicable_resultado = aplicable_resultado;
    }
}
