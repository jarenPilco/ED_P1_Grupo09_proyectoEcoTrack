/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.Interfaces;

/**
 *
 * @author USER
 */
public interface Iterador<T>{
    boolean tieneSiguiente();

   
    boolean tieneAnterior();

   
    T siguiente();

   
    T anterior();

   
    void reiniciar();
    
}
