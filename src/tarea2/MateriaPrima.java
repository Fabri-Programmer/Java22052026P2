/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tarea2;

/**
 *
 * @author UPN
 */
public class MateriaPrima {

    public MateriaPrima(int idMateriaPrima, String NombreMateriaPrima) {
        this.idMateriaPrima = idMateriaPrima;
        this.NombreMateriaPrima = NombreMateriaPrima;
    }

    @Override
    public String toString() {
        return "\nidMateriaPrima: " + idMateriaPrima + "\nNombreMateriaPrima: " + NombreMateriaPrima + '}';
        
    }
    
    private int idMateriaPrima;
    private String NombreMateriaPrima;
}
