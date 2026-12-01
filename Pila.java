/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uthh.edd.unidad2.pilas;

/**
 *
 * @author jesus
 */
public class Pila {
    private NodoPila tope;
    private int tamanio;

    public Pila() {
        this.tope = null;
        this.tamanio = 0;
    }


    public boolean isEmpty() {
        return tope == null;
    }

    public int getTamanio() {
        return tamanio;
    }

  
    private void validarNoVacia() {

        if (isEmpty()) {
            throw new IllegalStateException("La pila esta vacia");
        }

    }


    public void push(int valor) {
        NodoPila nuevo = new NodoPila(valor);
        nuevo.setSiguiente(tope);
        tope = nuevo;
        tamanio++;

    }

    public int pop() {
    validarNoVacia();
        int valor = tope.getDato();
        tope = tope.getSiguiente();
        tamanio--;
        return valor;

    }

    public int peek() {
        validarNoVacia();
        return tope.getDato();

    }


    public void mostrarPila() {

        if (isEmpty()) {
         System.out.println("La pila esta vacia.");
         return;

    }

    System.out.print("Tope -> ");

    NodoPila actual = tope;

    while (actual != null) {

        System.out.print(actual.getDato());

        if (actual.getSiguiente() != null) {
            System.out.print(" -> ");
     }

     actual = actual.getSiguiente();

    }

    System.out.println(" -> null");

    }

}

