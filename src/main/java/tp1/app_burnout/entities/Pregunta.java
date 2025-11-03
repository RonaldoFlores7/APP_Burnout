package tp1.app_burnout.entities;
import jakarta.persistence.*;

@Entity
@Table(name = "Pregunta")
public class Pregunta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idPregunta;

    @Column(name = "texto_p", nullable = false, length = 300)
    private String texto_p;

    @Column(name = "orden", nullable = false)
    private int orden;

    @Column(name = "tipo_respuesta", nullable = false)
    private int tipo_respuesta;

    public Pregunta() {}

    public Pregunta(int idPregunta, String texto_p, int orden, int tipo_respuesta) {
        this.idPregunta = idPregunta;
        this.texto_p = texto_p;
        this.orden = orden;
        this.tipo_respuesta = tipo_respuesta;
    }

    public int getIdPregunta() {
        return idPregunta;
    }

    public void setIdPregunta(int idPregunta) {
        this.idPregunta = idPregunta;
    }

    public String getTexto_p() {
        return texto_p;
    }

    public void setTexto_p(String texto_p) {
        this.texto_p = texto_p;
    }

    public int getOrden() {
        return orden;
    }

    public void setOrden(int orden) {
        this.orden = orden;
    }

    public int getTipo_respuesta() {
        return tipo_respuesta;
    }

    public void setTipo_respuesta(int tipo_respuesta) {
        this.tipo_respuesta = tipo_respuesta;
    }

}
