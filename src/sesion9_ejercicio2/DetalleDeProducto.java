/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sesion9_ejercicio2;

/**
 *
 * @author Usuario
 */
public class DetalleDeProducto {
    private double cantidadUsada;
    
    private Producto producto;
    private MateriaPrima materiaPrima;

    // Constructor
    public DetalleDeProducto(double cantidadUsada, Producto producto, MateriaPrima materiaPrima) {
        this.cantidadUsada = cantidadUsada;
        this.producto = producto;
        this.materiaPrima = materiaPrima;
    }

    // Getters y Setters
    public double getCantidadUsada() {
        return cantidadUsada;
    }

    public void setCantidadUsada(double cantidadUsada) {
        this.cantidadUsada = cantidadUsada;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    public MateriaPrima getMateriaPrima() {
        return materiaPrima;
    }

    public void setMateriaPrima(MateriaPrima materiaPrima) {
        this.materiaPrima = materiaPrima;
    }
}
