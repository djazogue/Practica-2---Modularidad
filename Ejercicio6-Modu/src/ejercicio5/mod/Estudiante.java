/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio5.mod;

/**
 *
 * @author Lenovot490
 */
public abstract class Estudiante {
    protected String nombre;
    protected double[] notas;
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
