package tp1.app_burnout.dtos;

public class PreguntaDTO {
    private int idPregunta;
    private String texto_p;
    private int orden;
    private int tipo_respuesta;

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
