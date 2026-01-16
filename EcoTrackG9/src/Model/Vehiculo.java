/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;
import java.io.Serializable;
/**
 *
 * @author USER
 */
public class Vehiculo implements Serializable {
    private static final long serialVersionUID = 1L;
    private String idVehiculo;
    private double capacidadMax;
    private double cargaActual;
    private Zona zonaAsignada;

    public Vehiculo(String idVehiculo, double capacidadMax) {
        this.idVehiculo = idVehiculo;
        this.capacidadMax = capacidadMax;
        this.cargaActual=0.0;
        this.zonaAsignada=null;
    }
    
    public boolean isFull() {
        return cargaActual >= capacidadMax;
    }
    
    public boolean agregarCarga(double peso) {
        if (cargaActual + peso <= capacidadMax) {
            cargaActual += peso;
            return true;
        }
        return false;
    }
    
    public void descargarVehiculo() {
        cargaActual = 0.0;
    }

    public String getIdVehiculo() {
        return idVehiculo;
    }

    public void setIdVehiculo(String idVehiculo) {
        this.idVehiculo = idVehiculo;
    }

    public double getCapacidadMax() {
        return capacidadMax;
    }

    public void setCapacidadMax(double capacidadMax) {
        this.capacidadMax = capacidadMax;
    }

    public double getCargaActual() {
        return cargaActual;
    }

    public void setCargaActual(double cargaActual) {
        this.cargaActual = cargaActual;
    }

    public Zona getZonaAsignada() {
        return zonaAsignada;
    }

    public void setZonaAsignada(Zona zonaAsignada) {
        this.zonaAsignada = zonaAsignada;
    }

    @Override
    public String toString() {
        return "Vehiculo{" + "idVehiculo=" + idVehiculo + ", capacidadMax=" + capacidadMax + ", cargaActual=" + cargaActual + ", zonaAsignada=" + zonaAsignada + '}';
    }
    
    
    
    
    
    
}
