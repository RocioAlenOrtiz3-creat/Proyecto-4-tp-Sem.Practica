package app.model;

public class Solicitud {
    private int id;
    private String dniPaciente;
    private String medicamento;
    private String estado;
    private String recetaTexto;

    public Solicitud() {}

    public Solicitud(int id, String dniPaciente, String medicamento, String estado, String recetaTexto) {
        this.id = id;
        this.dniPaciente = dniPaciente;
        this.medicamento = medicamento;
        this.estado = estado;
        this.recetaTexto = recetaTexto;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDniPaciente() {
        return dniPaciente;
    }

    public void setDniPaciente(String dniPaciente) {
        this.dniPaciente = dniPaciente;
    }

    public String getMedicamento() {
        return medicamento;
    }

    public void setMedicamento(String medicamento) {
        this.medicamento = medicamento;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getRecetaTexto() {
        return recetaTexto;
    }

    public void setRecetaTexto(String recetaTexto) {
        this.recetaTexto = recetaTexto;
    }

    @Override
    public String toString() {
        return "Solicitud [ID=" + id + ", Paciente=" + dniPaciente + ", Medicamento=" + medicamento +
               ", Estado=" + estado + ", Receta=" + recetaTexto + "]";
    }
}
