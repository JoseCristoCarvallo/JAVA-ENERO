import servicioBasico.Servicio;

public class Main {
    public static void main(String[] args) {
        Servicio agua= new Servicio("Agua", 2.5f);
        Servicio luz= new Servicio("luz",5f);
        float monto= 31f * agua.getConsumo();
        float monto2= 31f * luz.getConsumo();
        System.out.println(agua+" monto a pagar: "+monto);
        System.out.println(luz+" monto a pagar: "+monto2);
    }
}
