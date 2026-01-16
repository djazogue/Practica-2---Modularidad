/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ajustenotasmod;

/**
 *
 * @author labesp
 */
public class ReporteEstudiante implements IMostrarDatos {
    private Estudiante estudiante;
    private double promedioAntes;
    private double promedioDespues;

    public ReporteEstudiante(Estudiante estudiante, double promedioAntes, double promedioDespues) {
        this.estudiante = estudiante;
        this.promedioAntes = promedioAntes;
        this.promedioDespues = promedioDespues;
    }
    @Override
    public void mostrar() {
        System.out.println("Nombre: " + estudiante.getNombre());
        System.out.printf("Promedio antes del ajuste: %.2f\n",promedioAntes );
        System.out.printf("Promedio despues del ajuste: %.2f",promedioDespues);
    }
    
}
