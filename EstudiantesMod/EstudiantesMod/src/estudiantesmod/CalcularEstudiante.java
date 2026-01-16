/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package estudiantesmod;

/**
 *
 * @author labesp
 */
public class CalcularEstudiante implements ICalcularPromedio, IVerificar,MejorarNota{

    @Override
    public double calcular(double[] notas) {
        double suma=0;
        for (int i = 0; i < notas.length; i++) {
            suma+=notas[i];
        }
        return suma/notas.length;
    }

    @Override
    public boolean verificar(double promedio) {
        return promedio>=14;
    }

    @Override
    public double aplicar(double promedio) {
     return promedio+1;
    }
    
}
