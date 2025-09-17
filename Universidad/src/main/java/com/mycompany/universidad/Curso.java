/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.universidad;

/**
 *
 * @author krism
 */
public abstract class Curso {
    String nombreCurso;
    int codigoCurso;
    Profesor profesor;

    public Curso(String nombreCurso, int codigoCurso, Profesor profesor) {
        this.nombreCurso = nombreCurso;
        this.codigoCurso = codigoCurso;
        this.profesor = profesor;
    }

    public String getNombreCurso() {
        return nombreCurso;
    }

    public int getCodigoCurso() {
        return codigoCurso;
    }

    public Profesor getProfesor() {
        return profesor;
    }

    @Override
    public String toString() {
        return "Curso: " + nombreCurso + " (" + codigoCurso + ") - Profesor: " + profesor.getNombre(); 
    }
    
    
}
