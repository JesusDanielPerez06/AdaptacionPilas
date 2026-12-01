/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uthh.edd.unidad2.pilas;
import java.util.Scanner;
/**
 *
 * @author jesus
 */
public class MainPila {
    public static void main(String[] args) {

    Scanner teclado = new Scanner(System.in);
    Pila pila = new Pila();

    int opcion = 0;
    do {

        System.out.println();
        System.out.println("MENU DE NUESTRA PILA");
        System.out.println("=========================================");
        System.out.println("1. Apilar dato (push)");
        System.out.println("2. Desapilar dato (pop)");
        System.out.println("3. Ver el tope (peek)");
        System.out.println("4. Comprobar si esta vacia");
        System.out.println("5. Ver tamanio y mostrar pila");
        System.out.println("6. Salir");
        System.out.println("=========================================");
        System.out.print("Elige una opcion: ");

        opcion = teclado.nextInt();

        System.out.println();

     switch (opcion) {

         case 1:
             System.out.print("Ingresa el numero a apilar: ");
             int dato = teclado.nextInt();
             pila.push(dato);

             System.out.println("Dato apilado correctamente.");

             break;

         case 2:
             try {
                 int eliminado = pila.pop();
                 System.out.println("Elemento desapilado: " + eliminado);
                 
             } catch (IllegalStateException e) {
                 System.out.println("Error: " + e.getMessage());
                 
             }

             break;

         case 3:
             try {
                 System.out.println("El tope actual es: " + pila.peek());
             } catch (IllegalStateException e) {
                 System.out.println("Error: " + e.getMessage());
             }

             break;

         case 4:
             if (pila.isEmpty()) {
                 System.out.println("La pila esta vacia.");

             } else {
                 System.out.println("La pila contiene elementos.");
             }
             break;

         case 5:
             System.out.println("Tamanio actual: " + pila.getTamanio());
             pila.mostrarPila();
             break;

         case 6:
             System.out.println("Cerramos el programa.");
             break;

         default:
             System.out.println("Opcion no valida. Intenta nuevamente.");
     }

 } while (opcion != 6);

 teclado.close();

}

}

