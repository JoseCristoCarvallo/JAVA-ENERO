package registroTemperatura;

import java.util.Scanner;

public class Temperatura {
    public static void main(String[] args) {
        double temp [] = new double[7];
        Scanner leer = new Scanner(System.in);
        double tempMin= Integer.MAX_VALUE;
        double tempMax= Integer.MIN_VALUE;
        int dias= 0;

        for (int i= 0; i<7; i++) {
            System.out.print("Ingrese la temperatura " + (i + 1) + "#: ");
            temp[i] = leer.nextDouble();

            if (temp[i] < tempMin){
                tempMin = temp[i];
            }

            if (temp[i] > tempMax){
                tempMax = temp[i];
            }

            if(temp[i] > 30f){

                dias++;
            }
        }
        System.out.println("La temperatura mas Alta fue de: " +tempMax+" °C");
        System.out.println("La temperatura mas Baja fue de: " +tempMin+"°C");
        System.out.println("Fueron: " + dias + " Dias donde la temperatura se elevo" +
                "a mas de los 30°C");

    }
}
