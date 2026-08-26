package Veterinaria;

public class Mascota {
    private String nombre;
    private String especie;
    private int edad;
    private double peso;

    public Mascota(String nombre, int edad, String especie, double peso) {
        this.nombre = nombre;
        this.edad = edad;
        this.especie = especie;
        this.peso = peso;
    }

    public void actualizarPeso(){
        System.out.println("Ingresa el nuevo peso");

    }


    public void mostrarFicha(){
        System.out.println("Nombre: "+nombre+"\nEspecie: "+especie+"\nEdad: "+edad+"\nPeso: "+peso);
    }

    public void vacunar(){

    }
}
