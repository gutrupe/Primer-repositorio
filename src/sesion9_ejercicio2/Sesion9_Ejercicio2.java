/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sesion9_ejercicio2;

/**
 *
 * @author Usuario
 */
public class Sesion9_Ejercicio2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
    // 1. Creamos un par de materias primas
        MateriaPrima madera = new MateriaPrima(101, "Madera de Roble");
        MateriaPrima acero = new MateriaPrima(102, "Acero Inoxidable");
        MateriaPrima oro = new MateriaPrima(902, "Oro");
        // 2. Creamos un producto
        Producto mesa = new Producto(5001, "Mesa de Comedor Industrial", 50, 120.50);

        DetalleDeProducto detalleMadera = new DetalleDeProducto(4.5, mesa, madera); // 4.5 unidades de madera
        DetalleDeProducto detalleAcero = new DetalleDeProducto(2.0, mesa, acero);// 2.0 unidades de acero
        DetalleDeProducto detalleOro = new DetalleDeProducto(1.0, mesa, oro);// 2.0 unidades de acero
        // 4. Mostramos en consola para comprobar que todo está conectado
        System.out.println("--- DETALLE DE FABRICACIÓN ---");
        System.out.println("Producto: " + detalleMadera.getProducto().getNombre());
        
        System.out.println("\nMateriales utilizados:");
        System.out.println("- " + detalleMadera.getMateriaPrima().getNombre() + 
                           " (Cantidad: " + detalleMadera.getCantidadUsada() + ")");
                           
        System.out.println("- " + detalleAcero.getMateriaPrima().getNombre() + 
                           " (Cantidad: " + detalleAcero.getCantidadUsada() + ")");
        
        System.out.println("- " + detalleOro.getMateriaPrima().getNombre() + 
                           " (Cantidad: " + detalleOro.getCantidadUsada() + ")");
    }
    
}
