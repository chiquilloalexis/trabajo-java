/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author monty
 */
public class futbolista extends seleccion {
    int dorsal; 
    String demarcacion; 
    
    public futbolista(){
        
        super();
    }

    public futbolista(int dorsal, String demarcacion, int id, String Nombre, String Apellido, int Edad) {
        super(id, Nombre, Apellido, Edad);
        this.dorsal = dorsal;
        this.demarcacion = demarcacion;
    }
   public int getdorsal(){
    return dorsal;
    }
    public void setdorsal(int dorsal){
    this.dorsal= dorsal;
    } 
    public String getdemarcacion(){
    return demarcacion;
    }
    public void setdemarcacion(String demarcacion){
    this.demarcacion= demarcacion;
    }
    public void jugarpartido(){
        System.out.println("jugar partido");
        
    
    }
    public void Entrenar(){
        System.out.println("Entrenar");
        
    }
    
   @Override
   public void viajar(){
       System.out.println("el futbolista viajara");
   
   }
    
   public void concentrarse(){
       System.out.println("el futbolista se concentrara");
   
   }
}
