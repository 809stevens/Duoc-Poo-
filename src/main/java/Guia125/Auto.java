package Guia125;

public class Auto {
    //Atributos
    private String modelo;
    private String marca;
    private String color;
    private int anio;
    private double km;
    private String tipo;

    //metodo de constructor
    public Auto(String modelo, String marca, String color, int anio, double km, String tipo) {
        this.modelo = modelo;
        this.marca = marca;
        this.color = color;
        this.anio = anio;
        this.km = km;
        this.tipo = tipo;
    }


    //metodo getter y setter
    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public double getKm() {
        return km;
    }

    public void setKm(double km) {
        this.km = km;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    @Override
    public String toString() {
        return "Auto{" +
                "modelo='" + modelo + '\'' +
                ", marca='" + marca + '\'' +
                ", anio=" + anio +
                ", color='" + color + '\'' +
                ", km=" + km +
                ", tipo='" + tipo + '\'' +
                '}';
    }

    //metodos
    public void avanzar(int distancia){
        this.km = this.km + distancia;

        System.out.println("Avanzando: "+distancia +" km."+ "\nKm totales: "+this.km+"\n");

    }

    public void restroceder(int  distancia){
        this.km = this.km - distancia;
        System.out.println("Retrocediendo: "+distancia + " km."+"\nKm totales:"+this.km);

    }
}
