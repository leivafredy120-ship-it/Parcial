/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.examenejercicio1;

import java.util.Scanner;

/**
 *
 * @author FREDY
 */
public class ExamenEjercicio1 {

     public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Ingrese un número (1 o 2): ");
        int opcion = entrada.nextInt();
        
        
        
        
        

        if (opcion == 1) {
            
            System.out.print("Ingrese su nombre: ");
            String nombre = entrada.nextLine();

            System.out.print("Ingrese su edad: ");
            int edad = entrada.nextInt();

            System.out.println("Nombre: " + nombre);
            System.out.println("Edad: " + edad);

        } else if (opcion == 2) {
            System.out.print("Ingrese el valor del producto: ");
            double precio = entrada.nextDouble();

            double descuento = precio * 0.30;
            double precioFinal = precio - descuento;

            System.out.println("Descuento aplicado: Q" + descuento);
            System.out.println("Precio final: Q" + precioFinal);
        } else {
            System.out.println("Opción no válida.");
        }       
     }  
}
        
        
        
        
    
    
   
    