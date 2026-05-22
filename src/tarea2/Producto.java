/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tarea2;

/**
 *
 * @author UPN
 */
public class Producto {


    

    public Producto(int idproducto, String nombre, double CantidadRegistrada, double CostoDeFabricacion, MateriaPrima m) {
        this.idproducto = idproducto;
        this.nombre = nombre;
        this.CantidadRegistrada = CantidadRegistrada;
        this.CostoDeFabricacion = CostoDeFabricacion;
        this.m = m;
    }
    
    
    private int idproducto;
    private String nombre;
    private double CantidadRegistrada;
    private double CostoDeFabricacion;
    private MateriaPrima m;
    
    public void mostrarMateriaPrima()
    {
    System.out.println("Datos:");
    System.out.println(""+m);
     System.out.println("->->->->->->->->->->->->->->->->->->->->-> ");
     
    System.out.println("IdProducto -> "+idproducto);
    System.out.println("nombre -> "+nombre);
    System.out.println("CantidadRegistrada -> "+CantidadRegistrada);
    System.out.println("CostoDeFabricacion -> "+CostoDeFabricacion);
    System.out.println("->->->->->->->->->->->->->->->->->->->->-> ");
       
   
    }
    
    public double DetalleProducto()
    {
        System.out.println("CantidadUsada: "+CantidadRegistrada * CostoDeFabricacion);
        return CantidadRegistrada * CostoDeFabricacion;
    }
}
