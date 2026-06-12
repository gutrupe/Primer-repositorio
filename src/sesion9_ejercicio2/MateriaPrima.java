/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sesion9_ejercicio2;

/**
 *
 * @author Usuario
 */
public class MateriaPrima {
    // Atributos privados (-)
    private int idmateriaPrima;
    private String nombre;

    // Constructor
    public MateriaPrima(int idmateriaPrima, String nombre) {
        this.idmateriaPrima = idmateriaPrima;
        this.nombre = nombre;
    }

    // Getters y Setters
    public int getIdmateriaPrima() {
        return idmateriaPrima;
    }

    public void setIdmateriaPrima(int idmateriaPrima) {
        this.idmateriaPrima = idmateriaPrima;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
