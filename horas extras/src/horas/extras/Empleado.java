/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package horas.extras;

/**
 *
 * @author monty
 */
public class Empleado {
    String nombre;
    double cedula;
    double valorhora;
    double horastrabajadas;

    public Empleado(String nombre, double cedula, double valorhora, double horastrabajadas) {
        this.nombre = nombre;
        this.cedula = cedula;
        this.valorhora = valorhora;
        this.horastrabajadas = horastrabajadas;
    }
    
    public  double CalcularPago () {
        return horastrabajadas + (horastrabajadas * 0.25);
    }
    
    
    
    public void MostrarInformacion (){
    
    System.out.println("Nombre: + nombre");
    System.out.println("Cedula: + cedula");
    System.out.println("Horas trabajadas: + horastrabajadas");
    System.out.println("valor hora: + valorhora");
    
    
    }
    
}

    

