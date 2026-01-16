/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.Comparadores;

import Model.Residuo;
import java.util.Comparator;
import java.io.Serializable;

public class ComparadorResiduoPrioridad implements Comparator<Residuo>, Serializable {
    private static final long serialVersionUID = 1L;

    @Override
    public int compare(Residuo r1, Residuo r2) {
        return Integer.compare(r1.getPriorityAmbiental(), r2.getPriorityAmbiental());
    }
}