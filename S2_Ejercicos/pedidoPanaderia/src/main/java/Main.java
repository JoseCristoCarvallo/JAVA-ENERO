import panaderia.Pedido;

public class Main {
    public static void main(String[] args) {
        Pedido pedido1= new Pedido("P0001","Luis Gomez","pendiente");
        System.out.println(pedido1);
        pedido1.setEstado("En proceso");
        System.out.println(pedido1);
        pedido1.setEstado("entregado");
        System.out.println(pedido1);

    }
}
