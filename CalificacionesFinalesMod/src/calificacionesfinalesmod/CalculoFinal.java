/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package calificacionesfinalesmod;

/**
 *
 * @author Lenovot490
 */
public class CalculoFinal implements ICalcularPromedio,IPenalizar,IVerificar{
    @Override
    public double calcular(double[] notas) {
        double suma = 0;
        for (double nota : notas) {
            suma += nota;
        }
        return suma / notas.length;
    }

    @Override
    public double penalizar(double promedio) {
        return promedio - 1;
    }

    @Override
    public boolean aprobado(double promedio) {
        return promedio >= 10;
    }
 
}
