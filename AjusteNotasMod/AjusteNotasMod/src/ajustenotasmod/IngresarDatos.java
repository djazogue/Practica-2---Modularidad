package ajustenotasmod;


import ajustenotasmod.Estudiante;
import java.util.Scanner;
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author labesp
 */
public class IngresarDatos extends Estudiante{
    Scanner ac=new Scanner(System.in);

    @Override
    public void ingresarDatos() {
       System.out.print("Ingrese el nombre del estdudiante: ");
        nombre=ac.nextLine();
        System.out.print("Ingrese la cantidad de notas a ingresar: ");
        int n=ac.nextInt();
        ac.nextLine();
        notas = new double[n]; 
        for (int i = 0; i < n; i++) {
            System.out.println("Ingrese la nota "+(i+1)+":");
            notas[i]=ac.nextDouble();
        }
        
        ac.nextLine();
    }
    
}
