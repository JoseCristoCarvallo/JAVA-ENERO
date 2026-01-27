import example.Estudiante;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Estudiante> estudiantes= new ArrayList<>();
        estudiantes.add(new Estudiante("Roberto","Medicina", 18));
        estudiantes.add(new Estudiante("Cristo","Ingenieria", 18));
        System.out.println("Lista completa "+ estudiantes);


        estudiantes.add(new Estudiante("Hendrix","Marketing", 19));

        for(Estudiante estudiante: estudiantes){
            System.out.println(estudiante);
        }


    }
}
