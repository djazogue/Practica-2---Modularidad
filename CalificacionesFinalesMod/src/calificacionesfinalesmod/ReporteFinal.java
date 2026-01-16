/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package calificacionesfinalesmod;

/**
 *
 * @author Lenovot490
 */
public class ReporteFinal implements IMostrarDatos{
    private Estudiante estudiante;
    private double promedioOriginal;
    private double promedioPenalizado;
    private boolean aprobado;

    public ReporteFinal(Estudiante estudiante,
    double promedioOriginal,
    double promedioPenalizado,
    boolean aprobado) {
        this.estudiante = estudiante;
        this.promedioOriginal = promedioOriginal;
        this.promedioPenalizado = promedioPenalizado;
        this.aprobado = aprobado;
    }

    @Override
    public void mostrar() {
        System.out.println("Estudiante: " + estudiante.getNombre());
        System.out.printf("Promedio original: %.2f\n", promedioOriginal);
        System.out.printf("Promedio penalizado: %.2f\n", promedioPenalizado);
        System.out.println("Estado: " + (aprobado ? "APROBADO" : "REPROBADO"));
    }

}
