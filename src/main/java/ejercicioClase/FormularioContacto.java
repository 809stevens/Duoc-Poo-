package ejercicioClase;

public class FormularioContacto extends Formulario{
    private String nombreCompleto;
    private int telefono;

    public FormularioContacto(String nombre, int id, String email, String descripcion, String nombreCompleto, int telefono) {
        super(nombre, id, email, descripcion);
        this.nombreCompleto = nombreCompleto;
        this.telefono = telefono;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompletp(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public int getTelefono() {
        return telefono;
    }

    public void setTelefono(int telefono) {
        this.telefono = telefono;
    }

    @Override
    public void guardar() {
        System.out.println("Guradando contacto");
        this.setConsetimieto(true);

    }
}
