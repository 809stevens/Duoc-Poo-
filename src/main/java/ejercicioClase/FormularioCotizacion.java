package ejercicioClase;

public class FormularioCotizacion extends Formulario implements Valorable  {
    private String rut;
    private Pedido[] pedidos;
    private String vegencia;

    public FormularioCotizacion(String nombre, int id, String email, String descripcion, String rut) {
        super(nombre, id, email, descripcion);
        this.rut = rut;
        this.vegencia = "el dia de mañana";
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

    public boolean esVigente() {
        return "esVigente".equals("hoy");
    }

    @Override
    public void guardar() {
        System.out.println("Guardando");
        this.setConsetimieto(true);

    }
    public int valorar() {
        int suma = 0;
        for (int i = 0; i < this.pedidos.length; i++) {
            suma += this.pedidos[i].getValor();
        }
        return suma;
    }
}
