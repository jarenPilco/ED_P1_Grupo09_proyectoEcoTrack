/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;
import Model.Zona;
/**
 *
 * @author USER
 */
public class CalculadoraUtilidad {
    public static double calcularUtilidad(Zona z) {
        return z.getpRecolectado() - z.getpPendiente();
    }

    public static void actualizarUtilidad(Zona z) {
        double utilidad = calcularUtilidad(z);
        z.setUtilidad(utilidad);
        z.calculateUtilidad(); // Esto también actualiza la prioridad
    }
}
