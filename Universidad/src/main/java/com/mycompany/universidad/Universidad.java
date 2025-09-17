/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.universidad;

/**
 *
 * @author krism
 */
public class Universidad {

    public static void main(String[] args) {
        Profesor prof1=new Profesor("JJ",2456,"JJ.Soto25Potros.itson.edu.mx","Móviles");
        CursoPresencial curso1=new CursoPresencial("Aplicaciones Moviles", 2524,prof1,2);
         Estudiante e1 = new Estudiante("Luis", 278512, "luis@mail.com", "Ingenieria en Software", 7);
        Estudiante e2 = new Estudiante("Krisma", 289632, "krisma25@mail.com", "Ingenieria en Software", 7);
         Inscripcion<CursoPresencial> inscripcion = new Inscripcion<>(curso1);
      
        inscripcion.inscribirEstudiante(e1);
        inscripcion.inscribirEstudiante(e2);

        inscripcion.MostrarInscritos();
    }
}
