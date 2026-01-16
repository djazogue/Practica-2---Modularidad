/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package registroasistencia.mod;

/**
 *
 * @author Lenovot490
 */
public class ReporteAsistencia implements IMostrarDatos{
    private Estudiante estudiante;
    private double porcentaje;
    private boolean cumple;

    public ReporteAsistencia(Estudiante estudiante, double porcentaje, boolean cumple) {
        this.estudiante = estudiante;
        this.porcentaje = porcentaje;
        this.cumple = cumple;
    }
    
      
    @Override
    public void mostrar() {
        System.out.println("Nombre: "+estudiante.getNombre());
        System.out.printf("Porecentaje de asistencia: %.2f\n",porcentaje);
        System.out.println("Estado"+(cumple?"CUMPLE":" NO CUMPLE"));
    }
    
}
