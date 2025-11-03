package tp1.app_burnout.entities;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "Respuesta")
public class Respuesta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idRespuesta;

    @Column(name = "texto_resp", nullable = false, length = 100)
    private String texto_resp;

    @ManyToOne
    @JoinColumn(name = "idPregunta", nullable = false)
    private Pregunta pregunta;

    @ManyToOne
    @JoinColumn(name = "idCuestionario", nullable = false)
    private Cuestionario cuestionario;

    public Respuesta() {}

    public Respuesta(Cuestionario cuestionario, Pregunta pregunta, String texto_resp, int idRespuesta) {
        this.cuestionario = cuestionario;
        this.pregunta = pregunta;
        this.texto_resp = texto_resp;
        this.idRespuesta = idRespuesta;
    }

    public int getIdRespuesta() {
        return idRespuesta;
    }

    public void setIdRespuesta(int idRespuesta) {
        this.idRespuesta = idRespuesta;
    }

    public String getTexto_resp() {
        return texto_resp;
    }

    public void setTexto_resp(String texto_resp) {
        this.texto_resp = texto_resp;
    }

    public Pregunta getPregunta() {
        return pregunta;
    }

    public void setPregunta(Pregunta pregunta) {
        this.pregunta = pregunta;
    }

    public Cuestionario getCuestionario() {
        return cuestionario;
    }

    public void setCuestionario(Cuestionario cuestionario) {
        this.cuestionario = cuestionario;
    }
}
