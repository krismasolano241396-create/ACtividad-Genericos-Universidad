/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.universidad;

/**
 *
 * @author krism
 */
public class CursoPresencial extends Curso{
    private int Aula;

    public CursoPresencial(String nombreCurso, int codigoCurso, Profesor profesor, int Aula) {
        super(nombreCurso, codigoCurso, profesor);
        this.Aula=Aula;
    }

    public int getAula() {
        return Aula;
    }
    
}
