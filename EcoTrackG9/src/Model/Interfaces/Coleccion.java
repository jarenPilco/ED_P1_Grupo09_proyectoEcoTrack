/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.Interfaces;

/**
 *
 * @author USER
 */
public interface Coleccion<T>{
    void agregar(T elemento);    
    boolean eliminar(T elemento);
    boolean estaVacia();
    int obtenerTamano();
    boolean contiene(T elemento);
}
