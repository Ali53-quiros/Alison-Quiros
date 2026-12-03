/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package caso.programado.pkg2;

/**
 *
 * @author Laboratorio
 */
public class Habitacion {
    private int numero;
    private String tipo;
    private double precio;
    private String estadoA;

    public Habitacion(int numero, String tipo, double precio, String estadoA) {
        this.numero = numero;
        this.tipo = tipo;
        this.precio = precio;
        this.estadoA = estadoA;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public String getEstadoA() {
        return estadoA;
    }

    public void setEstadoA(String estadoA) {
        this.estadoA = estadoA;
    }
    


}
