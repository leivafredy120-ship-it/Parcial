/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.examenejercicio1;

import java.util.Scanner;

/**
 *
 * @author FREDY
 */
public class Frmacia {
     public static void main(String[] args) {
        
        double costo,descuento,precioFinal;
        Scanner entrada = new Scanner(System.in);

        System.out.print("Ingrese el costo del medicamento: ");
        costo = entrada.nextDouble();

         descuento = costo * 0.10;
         precioFinal = costo - descuento;

        System.out.println("Descuento aplicado: Q" + descuento);
        System.out.println("Precio final: Q" + precioFinal);
    }
    
}

