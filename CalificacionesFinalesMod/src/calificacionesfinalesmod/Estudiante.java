/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package calificacionesfinalesmod;

/**
 *
 * @author Lenovot490
 */
public abstract class Estudiante {
    protected String nombre;
    protected double [] notas;

    public Estudiante(String nombre, double[] notas) {
        this.nombre = nombre;
        this.notas = notas;
    }
    
  
    public Estudiante() {
    }

    public String getNombre() {
        return nombre;
    } 

    public double[] getNotas() {
        return notas;
    }
    
       
    public abstract void ingresarDatos();
}
