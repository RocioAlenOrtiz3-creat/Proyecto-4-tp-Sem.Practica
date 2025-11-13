package app.model;

public class Receta {
    private int idSolicitud;
    private String texto;

    public Receta() {}

    public Receta(int idSolicitud, String texto) {
        this.idSolicitud = idSolicitud;
        this.texto = texto;
    }

    public int getIdSolicitud() {
        return idSolicitud;
    }

    public void setIdSolicitud(int idSolicitud) {
        this.idSolicitud = idSolicitud;
    }

    public String getTexto() {
        return texto;
    }

    public void setTexto(String texto) {
        this.texto = texto;
    }

    @Override
    public String toString() {
        return "Receta [idSolicitud=" + idSolicitud + ", texto=" + texto + "]";
    }
}
