/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author monty
 */
public class entrenador extends seleccion {
    String idfederacion;
    
     public entrenador(){
        
        super();
    }

    public entrenador(String idfederacion, int id, String Nombre, String Apellido, int Edad) {
        super(id, Nombre, Apellido, Edad);
        this.idfederacion = idfederacion;
    }

    
   public String getidfederacion(){
    return idfederacion;
    }
    public void setidfederacion(String idfederacion){
    this.idfederacion= idfederacion;
    } 
    
    public void DirigirPartido(){
        System.out.println("Dirige el partido");
        
    
    }
    public void Entrenamiento(){
        System.out.println("Dirige entrenamiento");
        
    
    }
    
}
