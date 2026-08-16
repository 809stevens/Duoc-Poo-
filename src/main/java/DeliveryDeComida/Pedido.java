package DeliveryDeComida;

public class Pedido {
    private String id;
    private String estado;
    private String cliente;
    private String fechaHora;

    public Pedido(String cliente, String estado, String fechaHora, String id) {
        this.cliente = cliente;
        this.estado = estado;
        this.fechaHora = fechaHora;
        this.id = id;
    }

    public void agregarPedido(){

    }

    public void verEstado(){

    }

    public void mostrarPedido(){
        System.out.println("Cliente: "+cliente+"\nId: "+id+"\nEstado: "+estado+"\nFecha y hora: "+fechaHora);
    }
}
