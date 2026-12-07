/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package operaciones.justa;

/**
 *
 * @author monty
 */
import java.util.Scanner;
public class OperacionesJusta {

    
    public static void main(String[] args) {
    
       int operacion = 1;
       int numero1 = 5;
       int numero2= 6;
       int resultado = 0;
    
       if (operacion == 1){
           
           resultado = numero1 + numero2;
       
       System.out.print("el resultado de la suma es: " + resultado);
       
       }
       
       else if (operacion == 2){
       
       resultado = numero1 * numero2;
       
       System.out.print("el resultado de la multiplicacion es: " + resultado);
         
        
        
    }
    
       else if (operacion == 3){
       
       resultado = numero1 / numero2;
       
       System.out.print("el resultado de la division es: " + resultado);
       
}

 
    
    else if (operacion == 4){
       
       resultado = numero1 - numero2;
       
       System.out.print("el resultado de la resta es: " + resultado);
       
 }
    else {
              System.out.println( "no se encontro respuesta");
        
        }
}
}
