/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio5.mod;

/**
 *
 * @author Lenovot490
 */
public class CalcularPromedios implements IPromedio,IBajar{

    @Override
    public double calcular(double[] notas) {
        double suma=0;
        for (double n:notas) {
            suma+=n;
        }
        return suma/notas.length;
    }

    @Override
    public void bajar(double[] notas) {
        for (int i = 0; i < notas.length; i++) {
            if (notas[i]<8) {
                notas[i]=0;
            }
            
        }
    }
    
}
