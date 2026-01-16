/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.Comparadores;

import Model.Vehiculo; 
import java.util.Comparator;
import java.io.Serializable;


public class ComparadorPorPrioridad implements Comparator<Vehiculo>, Serializable {
    
    private static final long serialVersionUID = 1L;

    @Override
    public int compare(Vehiculo v1, Vehiculo v2) {

        
        int p1 = v1.getZonaAsignada().getPrioridad(); 
        int p2 = v2.getZonaAsignada().getPrioridad();
        
        return Integer.compare(p1, p2);
    }
}