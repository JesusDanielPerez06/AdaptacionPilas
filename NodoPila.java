/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uthh.edd.unidad2.pilas;

/**
 *
 * @author jesus
 */
public class NodoPila {
    private int dato;
    private NodoPila siguiente;

    // Constructor que inicializa el nodo sin enlace siguiente
    public NodoPila(int dato) {
        this.dato = dato;
        this.siguiente = null;
    }

    // Constructor que permite crear un nodo enlazado
    public NodoPila(int dato, NodoPila siguiente) {
        this.dato = dato;
        this.siguiente = siguiente;
    }

    // Obtiene el dato almacenado
    public int getDato() {
        return dato;
    }

    // Modifica el dato almacenado
    public void setDato(int dato) {
        this.dato = dato;
    }

    // Obtiene la referencia al siguiente nodo
    public NodoPila getSiguiente() {
        return siguiente;
    }

    // Modifica la referencia al siguiente nodo
    public void setSiguiente(NodoPila siguiente) {
        this.siguiente = siguiente;
    }

}

