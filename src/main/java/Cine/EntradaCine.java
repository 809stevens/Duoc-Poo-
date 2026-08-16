package Cine;

public class EntradaCine {
    private String pelicula;
    private String sala;
    private double precio;
    private String asiento;

    public EntradaCine(String asiento, String pelicula, double precio, String sala) {
        this.asiento = asiento;
        this.pelicula = pelicula;
        this.precio = precio;
        this.sala = sala;
    }

    public void validarAcceso(){

    }

    public void cambiarAiento(){

    }

    public void mostrarticket(){
        System.out.println("Pelicula: "+pelicula+"\nSala: "+sala+"\nAsiento: "+asiento+"\nPrecio: "+precio);
    }
}
