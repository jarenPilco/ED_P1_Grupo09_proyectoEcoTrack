/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;
import java.util.Arrays;
import java.util.List;
/**
 *
 * @author USER
 */
public class ConstantesUsadas {
     public static final List<String> TIPOS_RESIDUO = Arrays.asList(
        "organico",
        "plastico",
        "vidrio",
        "metal",
        "electronico",
        "papel"
    );

    public static final double MAX_CAPACIDAD_VEHICULO = 5000.0;

 
    public static final int UMBRAL_URGENCIA = 7;

 
    public static final String ARCHIVO_DATOS = "EcoTrack.datos.dat";

 
    public static final String ARCHIVO_ESTADISTICAS = "EcoTrack_Estadisticas.txt";

  
    public static final List<String> ZONAS_PREDEFINIDAS = Arrays.asList(
        "Centro",
        "Norte",
        "Sur",
        "Noreste",
        "Noroeste",
        "Industrial",
        "Residencial"
    );

   
    private ConstantesUsadas() {
        // Clase de utilidad, no debe instanciarse
    }
}
