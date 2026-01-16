/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package notaminimamod;

/**
 *
 * @author Lenovot490
 */
public class CalculoNotas implements ICalcularPromedio,IPromedio,IAjustarNotas {

    @Override
    public double calcular(double[] notas) {
       double suma= 0;
        for (double n:notas) {
            suma+=n;
        }
        return suma/notas.length;
    }

    @Override
    public boolean valido(double promedio) {
       return promedio>=10;  
    }

    @Override
    public void ajustar(double[] notas) {
        for (int i = 0; i < notas.length; i++) {
            if (notas[i]<10) {
                notas[i]=10;
            }
        }
    }
    
}
