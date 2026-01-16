/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import Model.Residuo;
import Model.Interfaces.Coleccion;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import Model.Estructuras.ListaCircular;
/**
 *
 * @author USER
 */
public class GestorDeResiduo {
    private Coleccion<Residuo> listaResiduos;

    public GestorDeResiduo(Coleccion<Residuo> listaResiduos) {
        this.listaResiduos = listaResiduos;
    }
    
    public void registrarResiduo(Residuo r) {
        listaResiduos.agregar(r);
    }
    
    public void ordenar(Comparator<Residuo> criterio) {
        if (listaResiduos instanceof ListaCircular) {
            ListaCircular<Residuo> listaCircular = (ListaCircular<Residuo>) listaResiduos;

            // Obtener todos los elementos
            List<Residuo> elementos = new ArrayList<>();
            ListaCircular<Residuo>.IteradorCircular iterador = listaCircular.iterador();
            while (iterador.tieneSiguiente()) {
                elementos.add(iterador.siguiente());
            }

            // Ordenar la lista
            elementos.sort(criterio);

            // Limpiar la lista circular
            listaCircular.limpiar();

            // Agregar los elementos ordenados
            for (Residuo r : elementos) {
                listaCircular.agregar(r);
            }
        }
    }
    
    
    public List<Residuo> obtenerTodosResiduos() {
        List<Residuo> resultado = new ArrayList<>();
        
        if (listaResiduos instanceof Model.Estructuras.ListaCircular) {
            Model.Estructuras.ListaCircular<Residuo> listaCircular = 
                (Model.Estructuras.ListaCircular<Residuo>) listaResiduos;
            
            ListaCircular<Residuo>.IteradorCircular iterador = listaCircular.iterador();
            while (iterador.tieneSiguiente()) {
                resultado.add(iterador.siguiente());
            }
        }
        
        return resultado;
    }
    
    public Residuo buscarPorId(String id) {
        if (listaResiduos instanceof Model.Estructuras.ListaCircular) {
            @SuppressWarnings("unchecked")
            Model.Estructuras.ListaCircular<Residuo> listaCircular = 
                (Model.Estructuras.ListaCircular<Residuo>) listaResiduos;
            
            return listaCircular.buscar(r -> r.getId().equals(id));
        }
        return null;
    }
    
    public Coleccion<Residuo> getListaResiduos() {
        return listaResiduos;
    }
 

}

    
