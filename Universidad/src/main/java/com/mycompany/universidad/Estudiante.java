/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.universidad;

/**
 *
 * @author krism
 */
public class Estudiante extends Persona{
    private String carrera;
    private int semestre;
    
    public Estudiante(String nombre, int id, String correo, String carrera, int semestre) {
        super(nombre, id, correo);
        this.carrera= carrera;
        this.semestre= semestre;
    }

    public String getCarrera() {
        return carrera;
    }

    public int getSemestre() {
        return semestre;
    }
    
}
