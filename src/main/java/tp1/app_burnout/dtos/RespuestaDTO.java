package tp1.app_burnout.dtos;

import tp1.app_burnout.entities.Cuestionario;
import tp1.app_burnout.entities.Pregunta;

public class RespuestaDTO {
    private int idRespuesta;
    private String texto_resp;
    private Pregunta pregunta;
    private Cuestionario cuestionario;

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
