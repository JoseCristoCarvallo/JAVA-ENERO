import robot.Sensor;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Sensor[] sensores = new Sensor[8];
        int nSensores= 0;
        Scanner leer= new Scanner(System.in);

        for (int i= 0; i < sensores.length;  i++){
            System.out.println("Sensor " + (i+1)+ ": ");
            System.out.printf("ID: ");
            int id= leer.nextInt();
            System.out.printf("Distancia: ");
            double distancia= leer.nextDouble();
            sensores[i] = new Sensor(id,distancia);

            if (sensores[i].getDistancia() < 20f){
                nSensores ++;
            }
        }

        System.out.println("Lista Sensores");
        for (int i= 0; i<sensores.length; i++){
            System.out.println("Sensor #" + (i+1) + sensores[i]);
        }
        System.out.println("Obstaculo a menos de 20 cm sensores: " + nSensores);

    }
}
