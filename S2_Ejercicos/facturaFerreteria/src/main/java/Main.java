import ferreteria.Factura;

public class Main {
    public static void main(String[] args) {
        Factura factura1= new Factura("c0001","Manuel Gomez", 125.5f);
        float iva= 0.15f;
        float totalapagar= factura1.getMonto()* iva + factura1.getMonto();

        System.out.println(factura1);
        System.out.println("total a pagar junto al IVA: " + totalapagar);


    }

}
