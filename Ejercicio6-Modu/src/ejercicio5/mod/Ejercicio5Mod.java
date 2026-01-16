/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio5.mod;

/**
 *
 * @author Lenovot490
 */
public class Ejercicio5Mod {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here

        
        Estudiante estudiante= new IngresarDatos();
        estudiante.ingresarDatos();
        
        CalcularPromedios calcular= new CalcularPromedios();
        double promedio= calcular.calcular(estudiante.getNotas());
        calcular.bajar(estudiante.getNotas());
        double promedioD=calcular.calcular(estudiante.getNotas());
         IMostrarDatos reporte= new ReportePromedio(estudiante,promedio,promedioD);
         reporte.mostrar();
    }
    
}
