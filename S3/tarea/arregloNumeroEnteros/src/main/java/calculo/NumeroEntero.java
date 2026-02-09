package calculo;

import java.util.Scanner;

public class NumeroEntero {
    public static void main(String[] args) {
        int numerosEnteros [] = new int [10];
        Scanner leer = new Scanner(System.in);
        int max= Integer.MIN_VALUE;
        int min= Integer.MAX_VALUE;
        int suma= 0;

        for (int i= 0; i<10; i++){

            System.out.printf("Numero "+(i+1)+"#: ");
            numerosEnteros[i]= leer.nextInt();
            suma += numerosEnteros [i];

            if (numerosEnteros[i] < min){
                min = numerosEnteros[i];
            }

            if(numerosEnteros[i] > max){
                max = numerosEnteros[i];
            }
        }
        int promedio= suma /10;

        System.out.println("La suma es: " + suma);
        System.out.println("El promedio es: " + promedio);
        System.out.println("El maximo es: " + max);
        System.out.println("El min es: " + min);


    }

    }
