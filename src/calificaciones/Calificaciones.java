/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package calificaciones;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class Calificaciones {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        Scanner sc= new Scanner(System.in);
int opcion;

do {
    System.out.println("1. Ingresar calificacion");
    System.out.println("2. Salir");
    System.out.print("Elige una opcion: ");

    opcion = sc.nextInt();

    switch(opcion) {
        case 1:
            // aqui va tu sistema de calificacion
        System.out.println("ingresa la calificacion del alumno:");
        int calificacion = sc.nextInt();
        int rango =(int) calificacion / 10;
        if(calificacion < 0||calificacion > 100) {
    System.err.println("Calificacion invalida. Debe estar entre 0 y 100.");
     }
        else{
        switch(rango){
            case 10:
            case 9:
                System.out.println("calificacion: A");
            break;
            
            case 8:
                System.out.println("Calificacion: B");
            break;    
                
            case 7:
                System.out.println("calificacion: C");
            break;    
           
            case 6:
                System.out.println("calificacion: D");
            break;
            
            default:
                System.out.println("calificacion: F");
           }              
        
        }

        case 2:
            System.out.println("Saliendo...");
            break;

        default:
            System.err.println("Opcion invalida");
        }

    } while(opcion != 2);


    }
    
}
