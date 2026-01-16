/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.Comparadores;
import Model.Residuo;
import java.util.Comparator;
/**
 *
 * @author USER
 */
public class ComparadorPorTipo implements Comparator<Residuo> {
     @Override
    public int compare(Residuo a, Residuo b) {
        return a.getTipo().compareToIgnoreCase(b.getTipo());
    }

    public int comparar(Residuo a, Residuo b) {
        return compare(a, b);
    }

    public String getTipo(Residuo r) {
        return r.getTipo();
    }
}
