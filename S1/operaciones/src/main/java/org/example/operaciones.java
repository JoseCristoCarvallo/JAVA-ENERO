package org.example;
import java.util.Scanner;
import java.text.DecimalFormat;

public class operaciones {
    public static void main (String[] args)
    {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Suma de 2 numeros");
        System.out.print("Ingrese el primer numero: ");
        int num1 = entrada.nextInt();
        System.out.print("Ingrese el segundo numero: ");
        int num2 = entrada.nextInt();
        //sumando
        int  sum = num1 + num2;

        System.out.println("sumando las dos variables nos da= " + sum);
        //concatenando
        System.out.println("concatenando las dos variables nos da: ");
        System.out.println("la suma del primer numero: " + num1 + " y el segundo numero: " + num2 + " es: " + sum);
        System.out.println("");

        System.out.println("-------CON DECIMALES------");
        System.out.println("Suma de 2 numeros decimales");
        System.out.print("Ingrese el primer numero: ");
        double num3 = entrada.nextDouble();
        System.out.print("Ingrese el segundo numero: ");
        double num4 = entrada.nextDouble();

        double sumdeci= num3 + num4;
        System.out.println("La suma de estos decimales nos da: " +sumdeci);

    }
}
