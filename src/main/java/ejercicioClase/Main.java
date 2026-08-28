package ejercicioClase;

public class Main {
    public static void main(String[] args) {
        Pedido[] pedidos = {
                new Pedido("Pedido 1", 100),
                new Pedido("Pedido 2", 200),
                new Pedido("Pedido 3", 300),
        };

        Formulario formContact = new FormularioContacto(
                "Formulario de Contacto",
                1,
                "donkiwi@gmail.com",
                "Debe ser con consentimiento explicito",
                "Don Kiwi Kawaii",
                565555555
        );

        Formulario formCotizacion = new FormularioCotizacion(
                "Formulario de Cotización",
                2,
                "donkiwi@gmail.com",
                "Debe ser con consentimiento explicito",
                "11111111-1"
        );

        Formulario formVenta = new FormularioVentas(
                "Formulario de Cotización",
                3,
                "donkiwi@gmail.com",
                "Debe ser con consentimiento explicito",
                "11111111-1"
        );

        System.out.println(formContact.getEmail());

    }
}
