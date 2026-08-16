package Clinica;

public class Paciente {
    private String idPaciente;
    private String nombreCompleto;
    private String fechaNacimiento;
    private String numTelefono;

    public Paciente(String fechaNacimiento, String numTelefono, String nombreCompleto, String idPaciente) {
        this.fechaNacimiento = fechaNacimiento;
        this.numTelefono = numTelefono;
        this.nombreCompleto = nombreCompleto;
        this.idPaciente = idPaciente;
    }

    public void mayorDeEdad(){

    }

    public void medicar(){

    }

    public void mostrardatos(){
        System.out.println("Nombre: "+nombreCompleto+"\nId: "+idPaciente+"\nFecha de nacimiiento: "+fechaNacimiento+
                "\nNumero de telefono: "+numTelefono);
    }
}
