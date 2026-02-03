package example.models;

/*
 * Clase modelo Student
 * Version: 1.0
 * Autor: joseCristo
 *
 * Propósito:
 *  - Representa la entidad "estudiante" con atributos privados.
 *  - Provee constructores, getters y setters y un toString() para mostrar datos.
 */

public class Student {
    // Atributos privados: encapsulamiento (solo accesibles mediante métodos)
    private String firstName;
    private String lastName;
    private int age;

    // Constructor vacío (útil si quieres crear un objeto y luego fijar valores)
    public Student() {
    }

    // Constructor con parámetros para inicializar los atributos al crear el objeto
    public Student(String firstName, String lastName, int age) {
        this.firstName = firstName; // this refiere al atributo del objeto
        this.lastName = lastName;
        this.age = age;
    }

    // Getters y setters: métodos públicos para leer y modificar atributos privados
    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    // toString(): define cómo se imprime un Student con System.out.println(student)
    @Override
    public String toString() {
        return "Student{" +
                "firstName='" + firstName + '\'' +   // muestra firstName
                ", lastName='" + lastName + '\'' +    // muestra lastName
                ", age=" + age +                      // muestra age
                '}';
    }
}
