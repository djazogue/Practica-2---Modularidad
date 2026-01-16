/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package calificacionesfinalesmod;

/**
 *
 * @author Lenovot490
 */
public class CalificacionesFinalesMod {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Estudiante estudiante = new IngresarDatos();
        estudiante.ingresarDatos();

        CalculoFinal calculo = new CalculoFinal();

        double promedioOriginal = calculo.calcular(estudiante.getNotas());
        double promedioPenalizado = calculo.penalizar(promedioOriginal);
        boolean estado = calculo.aprobado(promedioPenalizado);

        IMostrarDatos reporte = new ReporteFinal(estudiante,promedioOriginal,promedioPenalizado,estado);

        reporte.mostrar();
    }
    
}
