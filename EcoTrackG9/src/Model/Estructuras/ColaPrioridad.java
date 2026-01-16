/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.Estructuras;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
/**
 *
 * @author USER
 */
public class ColaPrioridad<T>implements Serializable{
    private List<Nodo<T>> elementos;
    private Comparator<T> comparador;

    public ColaPrioridad(Comparator<T> comparador) {
        this.elementos = new ArrayList<>();
        this.comparador = comparador;
    }

    public void encolar(T elemento) {
        Nodo<T> nuevoNodo = new Nodo<>(elemento);
        elementos.add(nuevoNodo);
        
        // Ordenar usando el comparador (mayor prioridad primero)
        elementos.sort((n1, n2) -> comparador.compare(n2.getDato(), n1.getDato()));
    }

   
    public T desencolar() {
        if (estaVacia()) {
            return null;
        }
        return elementos.remove(0).getDato();
    }

    
    public T frente() {
        if (estaVacia()) {
            return null;
        }
        return elementos.get(0).getDato();
    }

    /**
     * Verifica si la cola está vacía
     */
    public boolean estaVacia() {
        return elementos.isEmpty();
    }

    /**
     * Obtiene el tamaño de la cola
     */
    public int obtenerTamano() {
        return elementos.size();
    }

    /**
     * Establece un nuevo comparador
     */
    public void setComparador(Comparator<T> comparador) {
        this.comparador = comparador;
        // Reordenar con el nuevo comparador
        elementos.sort((n1, n2) -> comparador.compare(n2.getDato(), n1.getDato()));
    }
    
 
   public List<T> obtenerTodos() {
       List<T> todos = new ArrayList<>();
       for (Nodo<T> nodo : elementos) {
           todos.add(nodo.getDato());
       }
       return todos;
    }
   
   // En ColaPrioridad.java, agrega este método:
    public Comparator<T> getComparador() {
        return comparador;
    }
}
