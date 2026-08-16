package TiendaLinea;

public class Producto {
    //atributos
    int precio;
    int stock;
    int id;
    String nombre;

    public Producto(int id, String nombre, int precio, int stock) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    //metodos
    public void vender(){
        System.out.println("Vendiendo produdcto");
    }

   public void mostrarDatos(){
       System.out.println("ID: "+id+"\nNombre: "+nombre+"\nPrecio: "+precio+"\nStock: "+stock);
   }

   public void actualizarStock(){
       System.out.println("Stock actualizado");
   }
}
