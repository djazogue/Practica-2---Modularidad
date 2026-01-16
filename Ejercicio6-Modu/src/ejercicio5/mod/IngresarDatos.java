/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio5.mod;
import java.util.Scanner;
/**
 *
 * @author Lenovot490
 */
public class IngresarDatos extends Estudiante{
    Scanner ac= new Scanner(System.in);

    @Override
    public void ingresarDatos() {
        System.out.print("Ingrese el nombre del estudiante: ");
        nombre=ac.nextLine();
        System.out.print("Ingrese el numero de notas a ingresar: ");
        int n=ac.nextInt();
        ac.nextLine();
        notas=new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Ingrese nota "+(i+1)+": ");
            notas[i]=ac.nextDouble();
            
        }
    }
}
