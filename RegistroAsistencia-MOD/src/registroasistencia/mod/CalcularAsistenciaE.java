/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package registroasistencia.mod;

/**
 *
 * @author Lenovot490
 */
public class CalcularAsistenciaE implements ICalcularPromedio, IEvaluarAsistencia{

    @Override
    public double calcular(int[] asistencia) {
       int suma=0;
        for (int i :asistencia) {
            suma+=i;
        }
        return (suma*100)/asistencia.length;
    }

    @Override
    public boolean cumple(double porcentaje) {
        return porcentaje>=70;
    }
        
}
