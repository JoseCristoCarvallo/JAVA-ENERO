package example;

/*
 * Uso de ArrayList
 */

/*
 * Programa que usa ArrayList para almacenar números ingresados por el usuario
 * y elimina los números pares
 */

import java.util.ArrayList; // Permite usar listas dinámicas
import java.util.Scanner;   // Permite leer datos del teclado

public class Main {
    public static void main(String[] args) {

        // ArrayList dinámico para guardar números enteros
        ArrayList<Integer> numbers = new ArrayList<Integer>();

        int flag = 1; // Controla si el usuario quiere seguir ingresando datos
        int num;      // Guarda el número ingresado

        Scanner input = new Scanner(System.in); // Lectura desde teclado

        // Ciclo que se repite mientras el usuario no ingrese 0
        do {
            try {
                // Solicita un número al usuario
                System.out.print("Ingresa un numero: ");
                num = Integer.parseInt(input.nextLine());

                // Agrega el número a la lista
                numbers.add(num);

            } catch (Exception e) {
                // Captura errores si el dato no es un número
                System.out.println("Error: " + e.getMessage());
            }

            try {
                // Pregunta si desea ingresar otro número
                System.out.print("Deseas agregar otro numero? (0=No, 1=Si)");
                flag = Integer.parseInt(input.nextLine());

            } catch (Exception e) {
                // Captura error si se ingresa un valor inválido
                System.out.println("Error: " + e.getMessage());
            }

        } while (flag != 0); // Sale cuando el usuario ingresa 0

        // Muestra todos los números ingresados
        System.out.println("Numeros: " + numbers);

        /*
         * Eliminar los números pares
         */
        for (int number : numbers) {
            if (number % 2 == 0) { // Verifica si el número es par
                numbers.remove(number); // Elimina el número par
            }
        }

        // Muestra la lista final
        System.out.println("Numeros: " + numbers);
    }
}
