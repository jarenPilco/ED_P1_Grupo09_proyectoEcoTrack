/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;
import Model.Residuo;
import Model.Estructuras.Pila;
/**
 *
 * @author USER
 */
public class GestorDeReciclaje {
    private Pila<Residuo> pilaReciclaje;

    public GestorDeReciclaje(Pila<Residuo> pilaReciclaje) {
        this.pilaReciclaje = pilaReciclaje;
    }

    
    public void apilarResiduo(Residuo r) {
        pilaReciclaje.apilar(r);
    }

   
    public Residuo procesarResiduo() {
        return pilaReciclaje.desapilar();
    }

    
    public Residuo verSiguiente() {
        return pilaReciclaje.cima();
    }

    public boolean hayResiduosParaProcesar() {
        return !pilaReciclaje.estaVacia();
    }

 
    public int obtenerCantidadResiduos() {
        return pilaReciclaje.obtenerTamano();
    }

 
    public Pila<Residuo> getPilaReciclaje() {
        return pilaReciclaje;
    }
}
