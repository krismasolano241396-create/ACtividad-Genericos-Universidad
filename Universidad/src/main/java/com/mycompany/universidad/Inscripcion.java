/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.universidad;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author krism
 */
public class Inscripcion <T extends Curso>{
    private T curso;
    private List<Estudiante> inscritos;

    public Inscripcion(T curso) {
        this.curso = curso;
        this.inscritos = new ArrayList<>();
    }
    public void inscribirEstudiante(Estudiante e){
        inscritos.add(e);
    }
    public void removerEstudiante(Estudiante e){
        inscritos.remove(e);
    }
    public void MostrarInscritos(){
        System.out.println(curso.toString());
        System.out.println("Los Estudiantes Incritos son: ");
        for(Estudiante e: inscritos){
            System.out.println("- " + e.toString());
        }
        System.out.println("Total Inscritos: " + inscritos.size());
    }
}
