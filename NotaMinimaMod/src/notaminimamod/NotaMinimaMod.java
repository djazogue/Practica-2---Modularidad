/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package notaminimamod;
import java.util.Scanner;
/**
 *
 * @author Lenovot490
 */
public class NotaMinimaMod {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner ac =new Scanner(System.in);
        try{
        Estudiante estudiante = new IngresarEstudiante();
        estudiante.ingresarDatos();
        
        CalculoNotas calculo= new CalculoNotas();
        double promedio=calculo.calcular(estudiante.getNotas());
            if (!calculo.valido(promedio)) {
                calculo.ajustar(estudiante.getNotas());
                promedio = calculo.calcular(estudiante.getNotas());
            }
           IMostrarDatos reporte= new ReporteNotas(estudiante,promedio);
           reporte.mostrar();
        
        }catch(IllegalArgumentException e){
            System.out.println("Error"+ e.getMessage());
        }
    }
    
}
