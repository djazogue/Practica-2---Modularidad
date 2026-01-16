/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package estudiantesmod;
import java.util.Scanner;
/**
 *
 * @author labesp
 */
public class EstudiantesMod {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner ac=new Scanner(System.in);
        
        Estudiante estudiante= new IngresarDatos();
        estudiante.ingresarDatos();
        
        CalcularEstudiante calculo=new CalcularEstudiante();
        
        double promedio=calculo.calcular(estudiante.getNotas());
        boolean aprueba=calculo.verificar(promedio);
        
        System.out.println("Desea aplicar un punto extra mas?(1=SI/2=NO)");
        int n=ac.nextInt();
        ac.nextLine();
        if (n==1) {
            promedio=calculo.aplicar(promedio);
            
        }
        
        IMostrarDatos reporte= new ReporteEstudiante(estudiante,promedio,aprueba);
        reporte.mostrar();
        ac.close();
  
        
                
    }
    
}
