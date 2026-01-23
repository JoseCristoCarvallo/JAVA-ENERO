import cuentadeahorro.CuentaAhorro;

public class Main {
    public static void main(String[] args) {
        CuentaAhorro joseCristo= new CuentaAhorro(7, "Jose Cristo", 20000f);
        System.out.println(joseCristo);
        float deposito= 10000f;
        joseCristo.setSaldo(joseCristo.getSaldo()+deposito);
        System.out.println(joseCristo);

        float retiro= 15000f;
        joseCristo.setSaldo(joseCristo.getSaldo()-retiro);
        System.out.println(joseCristo);

    }
}
