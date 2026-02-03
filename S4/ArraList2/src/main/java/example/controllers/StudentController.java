package example.controllers;

import example.models.Student;
import java.util.ArrayList;

/*
 * StudentController:
 *  - Administra una colección dinámica de Student usando ArrayList<Student>.
 *  - Provee métodos para añadir estudiantes y obtener la lista.
 */

public class StudentController {

    // Lista dinámica que almacena objetos Student.
    // Observación: sería buena práctica declarar 'private' para encapsular mejor.
    ArrayList<Student> students;

    // Constructor: inicializa la lista vacía
    public StudentController() {
        students = new ArrayList<>(); // ArrayList se auto-redimensiona cuando es necesario
    }

    // Método para crear un student y añadirlo a la lista
    public void addStudent(String firstName, String lastName, int age) {
        Student student = new Student(firstName, lastName, age);
        students.add(student); // add añade el objeto al final de la lista
    }

    // Devuelve la lista de estudiantes
    // Atención: esto devuelve la referencia interna; si quieres protegerla, devuelve
    // una copia o Collections.unmodifiableList(students).
    public ArrayList<Student> getStudents() {
        return students;
    }
}
