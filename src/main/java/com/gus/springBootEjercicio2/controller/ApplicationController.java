
package com.gus.springBootEjercicio2.controller;

import com.gus.springBootEjercicio2.Paciente;
import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class ApplicationController {
    
    @GetMapping ("/paciente/traerPaciente")
    @ResponseBody
    public List <Paciente> traerPacientes(){
    
        List listaPaciente= new ArrayList <Paciente> ();
        
        listaPaciente.add(new Paciente(1L,1111,"AAAA","AAAA", LocalDate.of(2010, 2, 1)));
        listaPaciente.add(new Paciente(2L,2222,"BBBB","BBBB", LocalDate.of(2010, 2, 1)));
        listaPaciente.add(new Paciente(3L,3333,"CCCC","CCCC", LocalDate.of(1987, 2, 1)));
        listaPaciente.add(new Paciente(4L,3333,"DDDD","DDDD", LocalDate.of(1987, 2, 1)));
        
        
    
    
    return listaPaciente;}
    
    
    @GetMapping("/pacientes/menores")
    @ResponseBody
        public List<Paciente> traerMenores() {
            List<Paciente> listaPacientes = traerPacientes(); // Llamamos a tu método que ya tiene la lista
            LocalDate fechaActual = LocalDate.now();

            return listaPacientes.stream()
                    
                    .filter(p -> p.getFechaNacimiento() != null) //
                    .filter(p -> Period.between(p.getFechaNacimiento(), fechaActual).getYears() < 18)
                    .toList();
        }

        }
