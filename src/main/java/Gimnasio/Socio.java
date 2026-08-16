package Gimnasio;

public class Socio {
    private String nombreCompleto;
    private String plan;
    private String fechaVencimiento;
    private boolean pagoAlDia;

    public Socio(String fechaVencimiento, String plan, boolean pagoAlDia, String nombreCompleto) {
        this.fechaVencimiento = fechaVencimiento;
        this.plan = plan;
        this.pagoAlDia = pagoAlDia;
        this.nombreCompleto = nombreCompleto;
    }

    public void renovarMembresia() {

    }

    public void registrarAsistencia() {

    }

    public void activaMembresia() {

    }
}
