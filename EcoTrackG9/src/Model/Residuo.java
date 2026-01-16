/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;
import java.io.Serializable;
import java.time.LocalDate;
/**
 *
 * @author USER
 */
public class Residuo implements Serializable {
    private static final long serialVersionUID = 1L;
    private String id;
    private String nombre;
    private String tipo;
    private double peso;
    private LocalDate dateRecoleccion;
    private Zona zona;
    private int priorityAmbiental;

    public Residuo(String id, String nombre, String tipo, double peso, LocalDate dateRecoleccion, Zona zona, int priorityAmbiental) {
        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;
        this.peso = peso;
        this.dateRecoleccion = dateRecoleccion;
        this.zona = zona;
        this.priorityAmbiental = priorityAmbiental;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public LocalDate getDateRecoleccion() {
        return dateRecoleccion;
    }

    public void setDateRecoleccion(LocalDate dateRecoleccion) {
        this.dateRecoleccion = dateRecoleccion;
    }

    public Zona getZona() {
        return zona;
    }

    public void setZona(Zona zona) {
        this.zona = zona;
    }

    public int getPriorityAmbiental() {
        return priorityAmbiental;
    }

    public void setPriorityAmbiental(int priorityAmbiental) {
        this.priorityAmbiental = priorityAmbiental;
    }

    @Override
    public String toString() {
        return "Residuo{" + "id=" + id + ", nombre=" + nombre + ", tipo=" + tipo + ", peso=" + peso + ", dateRecoleccion=" + dateRecoleccion + ", zona=" + zona + ", priorityAmbiental=" + priorityAmbiental + '}';
    }
    
    
    
    
    
}
