/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio5.mod;

/**
 *
 * @author Lenovot490
 */
public class ReportePromedio implements IMostrarDatos{
    private Estudiante estudiante;
    private double promedioA;
    private double promedioD;

    public ReportePromedio(Estudiante estudiante, double promedioA, double promedioD) {
        this.estudiante = estudiante;
        this.promedioA = promedioA;
        this.promedioD = promedioD;
    }
     
    
    @Override
    public void mostrar() {
        System.out.println("Nombre: "+estudiante.getNombre());
        System.out.println("Notas finales: ");
        double [] notas= estudiante.getNotas();
        for (int i = 0; i < notas.length; i++) {
            System.out.println("Nota "+(i+1)+": "+notas[i]);
            
        }
        System.out.printf("Promedio antes de la modificacion: %.2f \n",promedioA);
        System.out.printf("Promedio despues del cambio: %.2f \n",promedioD);
    }
    
}
