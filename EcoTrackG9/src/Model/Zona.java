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
public class Zona implements Serializable{
    private static final long serialVersionUID = 1L;
    private String idZona;
    private String nombre;
    private double pRecolectado;
    private double pPendiente;
    private double utilidad;
    private int prioridad;

    public Zona(String idZona, String nombre) {
        this.idZona = idZona;
        this.nombre = nombre;
        this.pPendiente=0.0;
        this.pRecolectado=0.0;
        this.utilidad=0.0;
        this.prioridad=0;
        
    }

    public String getIdZona() {
        return idZona;
    }

    public void setIdZona(String idZona) {
        this.idZona = idZona;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getpRecolectado() {
        return pRecolectado;
    }

    public void setpRecolectado(double pRecolectado) {
        this.pRecolectado = pRecolectado;
    }

    public double getpPendiente() {
        return pPendiente;
    }

    public void setpPendiente(double pPendiente) {
        this.pPendiente = pPendiente;
    }

    public double getUtilidad() {
        return utilidad;
    }

    public void setUtilidad(double utilidad) {
        this.utilidad = utilidad;
    }

    public int getPrioridad() {
        return 1;
    }

    public void setPrioridad(int prioridad) {
        this.prioridad = prioridad;
    }
    
    
    //metodo para calcular la utilidad (u = P_recolectado - P_pendiente)
    public void calculateUtilidad() {
        this.utilidad = this.pRecolectado - this.pPendiente;
        this.prioridad = (int) Math.max(0, -this.utilidad);
    }

    @Override
    public String toString() {
        return "Zona{" + "idZona=" + idZona + ", nombre=" + nombre + ", pRecolectado=" + pRecolectado + ", pPendiente=" + pPendiente + ", utilidad=" + utilidad + ", prioridad=" + prioridad + '}';
    }
    
    

    
    
    
}
