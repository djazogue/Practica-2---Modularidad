/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package notaminimamod;

/**
 *
 * @author Lenovot490
 */
public class ReporteNotas implements IMostrarDatos {
    private Estudiante estudiante;
    private double promedio;

    public ReporteNotas(Estudiante estudiante, double promedio) {
        this.estudiante = estudiante;
        this.promedio = promedio;
    }
    
    

    @Override
    public void mostrar() {
        System.out.println("Nombre: "+estudiante.getNombre());
        System.out.println("Promedio: "+promedio);
    }
    
}
