/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package registroasistencia.mod;
import java.util.Scanner;
/**
 *
 * @author Lenovot490
 */
public class RegistroAsistenciaMOD {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner ac= new Scanner(System.in);
        
        Estudiante estudiante= new IngresarDatos();
        estudiante.ingresarDatos();
        
        CalcularAsistenciaE calculo= new CalcularAsistenciaE();
        
        double promedio=calculo.calcular(estudiante.getAsistencia());
        boolean cumple = calculo.cumple(promedio);
        
        IMostrarDatos reporte = new ReporteAsistencia(estudiante,promedio,cumple);
        reporte.mostrar();
    }
    
}
