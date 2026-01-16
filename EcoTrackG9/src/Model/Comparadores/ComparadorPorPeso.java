/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.Comparadores;
import Model.Residuo;
import java.io.Serializable;
import java.util.Comparator;
/**
 *
 * @author USER
 */
public class ComparadorPorPeso implements Comparator<Residuo>, Serializable{
    @Override
    public int compare(Residuo a, Residuo b) {
        return Double.compare(a.getPeso(), b.getPeso());
    }

    public int comparar(Residuo a, Residuo b) {
        return compare(a, b);
    }

    public double getPeso(Residuo r) {
        return r.getPeso();
    }
    
}
