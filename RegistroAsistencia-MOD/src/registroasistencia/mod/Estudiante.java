/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package registroasistencia.mod;

/**
 *
 * @author Lenovot490
 */
public abstract class Estudiante {
  protected String nombre;
  protected int[] asistencia;

    public Estudiante() {
    }

    public Estudiante(String nombre, int[] asistencia) {
        this.nombre = nombre;
        this.asistencia = asistencia;
    }

    public String getNombre() {
        return nombre;
    }

    public int[] getAsistencia() {
        return asistencia;
    }
  
  public abstract void ingresarDatos();
  
  
}
