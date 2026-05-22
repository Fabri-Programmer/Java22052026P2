/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tarea2;

/**
 *
 * @author UPN
 */
public class Tarea2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        MateriaPrima a = new MateriaPrima(7502,"antonio");
        Producto r = new Producto(7500,"fabri",10.00,50.00,a);
        
        r.mostrarMateriaPrima();
        r.DetalleProducto();
    }
    
}
