package ejercicioClase;

public abstract class Formulario {
    protected int id;
    protected String nombre;
    protected String descripcion;
    protected String email;
    protected boolean consetimieto = false;

    public Formulario(String nombre, int id, String email, String descripcion) {
        this.nombre = nombre;
        this.id = id;
        this.email = email;
        this.descripcion = "este formulario tiene un consentimieto";
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    protected boolean isConsetimieto() {
        return consetimieto;
    }

    protected void setConsetimieto(boolean consetimieto) {
        this.consetimieto = consetimieto;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // se debe guardarse en cada implementacion el consetimiento
    public abstract void guardar();


}
