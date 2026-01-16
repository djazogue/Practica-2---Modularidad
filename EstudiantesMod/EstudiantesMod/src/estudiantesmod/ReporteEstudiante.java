/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package estudiantesmod;

/**
 *
 * @author labesp
 */
public class ReporteEstudiante implements IMostrarDatos{
    private Estudiante estudiante;
    private double promedio;
    private boolean aprueba;


    public ReporteEstudiante(Estudiante estudiante, double promedio, boolean aprueba) {
        this.estudiante = estudiante;
        this.promedio = promedio;
        this.aprueba = aprueba;
    }

    @Override
    public void mostrar() {
        System.out.println("Nombre: "+ estudiante.getNombre());
        System.out.println("Promedio: "+promedio);
        System.out.println("Estado: "+(aprueba?"APROBADO":"REPROBADO"));

    }
    
    
}
