/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package registroasistencia.mod;
import java.util.Scanner;
/**
 *
 * @author Lenovot490
 */
public class IngresarDatos extends Estudiante{
    Scanner ac=new Scanner(System.in);

    @Override
    public void ingresarDatos() {
        System.out.print("Ingrese el nombre del estudiante: ");
        nombre=ac.nextLine();
        System.out.print("Ingrese el numero de dias de la semana: ");
        int n=ac.nextInt();
        ac.nextLine();
        
        asistencia= new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Dia "+(i+1)+"(1=Asistio, 0=Falta): ");
            asistencia[i]=ac.nextInt();
        }
        ac.nextLine();
    }
    
}
