/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ajustenotasmod;

/**
 *
 * @author labesp
 */
public class CalcularEstudiante implements ICalcularPromedio,IAjustarNotas{

   @Override
    public double calcular(double[] notas) {
        double suma = 0;
        for (double nota : notas) {
            suma += nota;
        }
        return suma / notas.length;
    }

    @Override
    public void ajustar(double[] notas) {
        for (int i = 0; i < notas.length; i++) {
            notas[i] += 0.5;
        }
    }
}
