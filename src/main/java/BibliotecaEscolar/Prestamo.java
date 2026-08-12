package BibliotecaEscolar;

public class Prestamo {
    //atribustos
    String fechaPrestamo;
    int montoPrestamo;
    float tasaPrestamo;
    int cuotas;

    //metodos
    public boolean solicitar(){
        return true;
    }

    public int pagarCuotas(int cuota){
        return 0;
    }

    public boolean terminarPrestamo(){
        return true;
    }

    //metodos constructor
    public Prestamo(int cuotas, String fechaPrestamo, int montoPrestamo, float tasaPrestamo) {
        this.cuotas = cuotas;
        this.fechaPrestamo = fechaPrestamo;
        this.montoPrestamo = montoPrestamo;
        this.tasaPrestamo = tasaPrestamo;
    }
}
