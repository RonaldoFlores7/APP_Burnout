package tp1.app_burnout.entities;
import jakarta.persistence.*;

@Entity
@Table(name = "Recomendacion")
public class Recomendacion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idRecomendacion;

    @Column(name = "titulo", nullable = false, length = 300)
    private String titulo;

    @Column(name = "descripcion", nullable = false, length = 500)
    private String descripcion;

    @Column(name = "aplicable_resultado", nullable = false)
    private int aplicable_resultado;

    public Recomendacion() {
    }

    public Recomendacion(int idRecomendacion, String titulo, String descripcion, int aplicable_resultado) {
        this.idRecomendacion = idRecomendacion;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.aplicable_resultado = aplicable_resultado;
    }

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
