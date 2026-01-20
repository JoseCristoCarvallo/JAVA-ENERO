package org.example;
import java.util.Scanner;


public class misdatos
{
    public static void main (String[]args)
    {

        int edad;
        String nombre;
        String pais;
        Scanner entrada = new Scanner(System.in);


        System.out.println("Ingrese su nombre completo: ");
        nombre = entrada.nextLine();

        System.out.println("Ingrese su país de origen:");
        pais= entrada.nextLine();

        System.out.println("Ingrese su edad:");
        edad = entrada.nextInt();

        System.out.println("Datos ingresados");
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("País: " +pais);




        entrada.close();



    }

}
