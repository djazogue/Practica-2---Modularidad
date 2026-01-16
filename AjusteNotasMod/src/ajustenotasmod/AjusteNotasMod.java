/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ajustenotasmod;
import java.util.Scanner;
/**
 *
 * @author labesp
 */
public class AjusteNotasMod {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner ac= new Scanner(System.in);
        
        Estudiante estudiante= new IngresarDatos();
        estudiante.ingresarDatos();
        
        CalcularEstudiante calculo= new CalcularEstudiante();
        double promedioAntes = calculo.calcular(estudiante.getNotas());
        calculo.ajustar(estudiante.getNotas());
        double promedioDespues= calculo.calcular(estudiante.getNotas());
        IMostrarDatos reporte=new ReporteEstudiante(estudiante,promedioAntes,promedioDespues);
        reporte.mostrar();
        ac.close();
          
    }
    
}
