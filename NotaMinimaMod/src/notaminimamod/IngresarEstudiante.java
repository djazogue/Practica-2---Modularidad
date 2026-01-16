/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package notaminimamod;
import java.util.Scanner;
/**
 *
 * @author Lenovot490
 */
public class IngresarEstudiante extends Estudiante{
    
    Scanner ac= new Scanner(System.in);

    @Override
    public void ingresarDatos() {
        System.out.print("Ingrese el nombre del estudiante: ");
        nombre=ac.nextLine();
        System.out.print("Ingrese la cantidad de notas: "); 
        int n=ac.nextInt();
        notas=new double[n];
        ac.nextLine();
        for (int i = 0; i < n; i++) {
            System.out.print("Ingrese la nota "+(i+1)+": ");
            double nota=ac.nextDouble();
            
            if (nota<0 || nota >10) {
                throw new IllegalArgumentException("Nota invalidad debe estar entre 0-10");
            }
            notas[i]=nota;
        }
    }
    
}
