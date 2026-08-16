package Clinica;

public class CitaMedica {
    private Paciente paciente;
    private String fechaHora;
    private String estado;
    private String motivo;

    public CitaMedica(String estado, Paciente paciente, String motivo, String fechaHora) {
        this.estado = estado;
        this.paciente = paciente;
        this.motivo = motivo;
        this.fechaHora = fechaHora;
    }

    public void cancelarCita() {

    }

    public void confirmarCita() {

    }

    public void atenderCita() {

    }
}
