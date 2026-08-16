package GestionAcademica;

public class Curso {
    private String nombreCurso;
    private String codigo;
    private int cantidadEstudiante;
    private int cupos;

    public Curso(String nombreCurso, int cupos, int cantidadEstudiante, String codigo) {
        this.nombreCurso = nombreCurso;
        this.cupos = cupos;
        this.cantidadEstudiante = cantidadEstudiante;
        this.codigo = codigo;
    }

    public void registrarEstudiante(){

    }

    public void cuposDisponible (){

    }

    public void mostrarDatos(){
        System.out.println("Nombre: "+nombreCurso+"\nCodigo: "+codigo+"\nCantidad de estudiante: "+cantidadEstudiante+
                "Cupos: "+cupos);
    }
}
