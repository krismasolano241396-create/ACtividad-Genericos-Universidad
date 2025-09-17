/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.universidad;

/**
 *
 * @author krism
 */
public class CursoVirtual extends Curso {
    private String Plataforma;

    public CursoVirtual(String nombreCurso, int codigoCurso, Profesor profesor, String Plataforma) {
        super(nombreCurso, codigoCurso, profesor);
        this.Plataforma= Plataforma;
    }

    public String getPlataforma() {
        return Plataforma;
    }
    
}
