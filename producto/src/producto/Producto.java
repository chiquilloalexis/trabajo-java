/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package producto;


/**
 *
 * @author monty
 */
public class producto {
    String codigo ;
    String nombre ;
    double precio ;

    public cafetera(String marca, String color) {
        this.marca = marca;
        this.color = color;
    }
    
    public void prepararcafe () {
        
        System.out.println("1. calentando agua a 90");
        System.out.println("2. filtrando el agua a travez del cafe molido");
        System.out.println("3. tu cafe esta listo");
    }
    
}
