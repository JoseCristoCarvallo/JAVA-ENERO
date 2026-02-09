package org.example.miPrimeraConect.modelo;

import lombok.Generated;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.GenericGenerator;
import org.openxava.annotations.Hidden;
import org.openxava.annotations.Required;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;

@Entity
@Getter
@Setter

public class Estudiante {
    @Id
    @Hidden
    @GeneratedValue(generator = "system-uuid")
    @GenericGenerator(name= "system-uuid", strategy = "uuid2")
    private String oid;

    @Column(length = 50, nullable = false)
    @Required(message = "El campo nombre es obligatorio")
    private String nombre;

    @Column(length = 50, nullable = false)
    @Required(message = "El campo apellido es obligatorio")
    private String apellido;

    @Column(length = 50, nullable = false)
    @Required(message = "El campo carrera es obligatorio")
    private String carrera;

    @Column(nullable = false)
    @Required(message = "El campo promedio es obligatorio")
    private int promedio;


}
