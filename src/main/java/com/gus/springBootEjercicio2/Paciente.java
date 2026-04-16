
package com.gus.springBootEjercicio2;

import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class Paciente {
    
    private Long id;
    private int dni;
    private String nombre;
    private String apellido;
    private LocalDate fNac;

    public Paciente(long par, int par1, String aaaa, LocalDate of) {
    }

    public Paciente(Long id, int dni, String nombre, String apellido, LocalDate fNac) {
        this.id = id;
        this.dni = dni;
        this.nombre = nombre;
        this.apellido = apellido;
        this.fNac = fNac;
    }

 public LocalDate getFechaNacimiento() {
    return fNac; // Cambia el throw por esto
}
    
    
}
