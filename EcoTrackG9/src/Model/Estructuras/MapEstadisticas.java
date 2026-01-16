/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.Estructuras;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
/**
 *
 * @author USER
 */
public class MapEstadisticas<K,V> implements Serializable{
     private List<NodoMapa<K, V>> buckets;
    private int capacidad;
    private int tamaño;

    /**
     * Clase interna para representar un nodo del mapa
     */
    private static class NodoMapa<K, V> implements Serializable{
        private K clave;
        private V valor;
        private NodoMapa<K, V> siguiente;

        public NodoMapa(K clave, V valor) {
            this.clave = clave;
            this.valor = valor;
            this.siguiente = null;
        }

        public K getClave() {
            return clave;
        }

        public V getValor() {
            return valor;
        }

        public void setValor(V valor) {
            this.valor = valor;
        }

        public NodoMapa<K, V> getSiguiente() {
            return siguiente;
        }

        public void setSiguiente(NodoMapa<K, V> siguiente) {
            this.siguiente = siguiente;
        }
    }

    public MapEstadisticas() {
        this.capacidad = 16;
        this.buckets = new ArrayList<>();
        this.tamaño = 0;
        
        // Inicializar buckets
        for (int i = 0; i < capacidad; i++) {
            buckets.add(null);
        }
    }


    private int obtenerIndice(K clave) {
        return Math.abs(clave.hashCode()) % capacidad;
    }

    public void put(K clave, V valor) {
        int indice = obtenerIndice(clave);
        NodoMapa<K, V> nodo = buckets.get(indice);

        // Buscar si la clave ya existe
        while (nodo != null) {
            if (nodo.getClave().equals(clave)) {
                nodo.setValor(valor);
                return;
            }
            nodo = nodo.getSiguiente();
        }

        // Insertar nuevo nodo al inicio del bucket
        NodoMapa<K, V> nuevoNodo = new NodoMapa<>(clave, valor);
        nuevoNodo.setSiguiente(buckets.get(indice));
        buckets.set(indice, nuevoNodo);
        tamaño++;
    }


    public V get(K clave) {
        int indice = obtenerIndice(clave);
        NodoMapa<K, V> nodo = buckets.get(indice);

        while (nodo != null) {
            if (nodo.getClave().equals(clave)) {
                return nodo.getValor();
            }
            nodo = nodo.getSiguiente();
        }

        return null;
    }


    public boolean contieneClave(K clave) {
        return get(clave) != null;
    }

    public void eliminar(K clave) {
        int indice = obtenerIndice(clave);
        NodoMapa<K, V> nodo = buckets.get(indice);
        NodoMapa<K, V> anterior = null;

        while (nodo != null) {
            if (nodo.getClave().equals(clave)) {
                if (anterior == null) {
                    buckets.set(indice, nodo.getSiguiente());
                } else {
                    anterior.setSiguiente(nodo.getSiguiente());
                }
                tamaño--;
                return;
            }
            anterior = nodo;
            nodo = nodo.getSiguiente();
        }
    }


    public Set<K> claves() {
        Set<K> conjuntoClaves = new HashSet<>();
        for (NodoMapa<K, V> nodo : buckets) {
            while (nodo != null) {
                conjuntoClaves.add(nodo.getClave());
                nodo = nodo.getSiguiente();
            }
        }
        return conjuntoClaves;
    }


    public Collection<V> valores() {
        List<V> listaValores = new ArrayList<>();
        for (NodoMapa<K, V> nodo : buckets) {
            while (nodo != null) {
                listaValores.add(nodo.getValor());
                nodo = nodo.getSiguiente();
            }
        }
        return listaValores;
    }


    public int obtenerTamano() {
        return tamaño;
    }

    public boolean estaVacio() {
        return tamaño == 0;
    }
}
