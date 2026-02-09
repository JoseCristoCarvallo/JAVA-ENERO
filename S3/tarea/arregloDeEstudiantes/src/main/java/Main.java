import Estudiantes.Estudiante;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Estudiante[] estudiantes  = new Estudiante [5];
        double notaMax= Integer.MIN_VALUE;
        double notaMin= Integer.MAX_VALUE;
        Scanner leer= new Scanner (System.in);
        double promedio= 0;
        String mejorEstudiante= "";

        for (int i=0; i<5; i++){
            System.out.println("Estudiante #" +(i+1));
            System.out.printf("Escriba su nombre: ");
            String nombre = leer.nextLine();

            System.out.printf("Escriba su edad: ");
            int edad= leer.nextInt();
            System.out.printf("Escriba su nota final: ");
            double notaFinal= leer.nextDouble();

            estudiantes[i] = new Estudiante(nombre,edad,notaFinal);

            leer.nextLine();

            if (estudiantes[i].getNotaFinal() > notaMax){
                notaMax = estudiantes[i].getNotaFinal();
                mejorEstudiante= estudiantes[i].getNombre();
            }

            promedio +=estudiantes[i].getNotaFinal();

        }
        promedio= promedio / estudiantes.length;

        System.out.println("Lista de estudiantes ");
        for (int i= 0; i < estudiantes.length; i++)
        {
            System.out.println("Estudiante #"+(i+1)+estudiantes[i]);
        }
        System.out.println("Promedio: "+ promedio);
        System.out.println("El mejor estudiante fue " + mejorEstudiante + " Con una nota de: "+ notaMax);


    }
}
