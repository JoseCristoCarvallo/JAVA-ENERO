import tienda.Producto;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        int n= 0;
        System.out.println("Ingrese el n productos a ingresar");
        n = leer.nextInt();
        Producto [] productos = new Producto [n];
        double precioMax= Integer.MIN_VALUE;
        String productoMasCaro= "";
        double valorTotal=0f;

        for (int i= 0; i < productos.length ; i++)
        {
            leer.nextLine();

            System.out.println("Producto #" + (i + 1) + ": ");
            System.out.printf("Codigo: ");
            String codigo= leer.nextLine();

            System.out.printf("Nombre: ");
            String nombre = leer.nextLine();

            System.out.printf("Precio: ");
            double precio = leer.nextDouble();
            leer.nextLine();

            productos [i] = new Producto(codigo, nombre, precio);

            valorTotal += productos[i].getPrecio();

            if (productos[i].getPrecio() > precioMax){
                precioMax = productos[i].getPrecio();
                productoMasCaro = productos[i].getNombre();
            }
        }
        System.out.println("Lista Productos ");
        for (int i= 0; i < productos.length; i++){
            System.out.println("Producto #"+(i+1)+productos[i]);
        }
        System.out.println("Valor total: "+ valorTotal);
        System.out.printf("Producto mas caro: ");
        System.out.printf(productoMasCaro + ": " + precioMax+ "C$");




    }
}
