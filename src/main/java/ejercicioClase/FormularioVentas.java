package ejercicioClase;

public class FormularioVentas extends Formulario implements Valorable {
    private String rut;
    private Pedido[] pedidos;
    private String medioPago;


    public FormularioVentas(String nombre, int id, String email, String descripcion, String rut) {
        super(nombre, id, email, descripcion);
        this.rut = rut;
    }

    public Pedido[] getPedidos() {
        return pedidos;
    }

    public void setPedidos(Pedido[] pedidos) {
        this.pedidos = pedidos;
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        this.rut = rut;
    }


    @Override
    public void guardar() {
        System.out.println("Guardando");
        this.setConsetimieto(true);

    }

    @Override
    public int valorar() {
        int suma = 0;
        for (int i = 0; i < this.pedidos.length; i++) {
            suma += this.pedidos[i].getValor();
        }
        return suma;
    }

}
