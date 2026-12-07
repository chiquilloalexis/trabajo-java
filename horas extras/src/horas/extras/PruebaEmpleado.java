/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package horas.extras;

/**
 *
 * @author monty
 */
public class PruebaEmpleado {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Empleado Empleado1 = new Empleado ("alexis", 1065855218, 10.000, 50);
        Empleado Empleado2 = new Empleado ("jose", 1065815733, 10.000, 80);
        Empleado Empleado3 = new Empleado ("maria", 1065815715, 10.000, 60);
        
    
        System.out.println("=== Empleado1 === ");
        
        Empleado1.MostrarInformacion();
        
        System.out.println("pago calculado: " + Empleado1.CalcularPago());
        
        System.out.println();
        
        System.out.println("=== Empleado2 === ");
        
        Empleado2.MostrarInformacion();
        
        System.out.println("pago calculado: " + Empleado2.CalcularPago());
        
        System.out.println("=== Empleado3 === ");
        
        Empleado3.MostrarInformacion();
        
        System.out.println("pago calculado: " + Empleado3.CalcularPago());
        
        System.out.println();
    }
    
}
