/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author monty
 */
public class masajista extends seleccion {
    String Titulacion;
    int AñosExperiencia;
    
     public masajista(){
        
        super();
    }

    public masajista(String Titulacion, int AñosExperiencia, int id, String Nombre, String Apellido, int Edad) {
        super(id, Nombre, Apellido, Edad);
        this.Titulacion = Titulacion;
        this.AñosExperiencia = AñosExperiencia;
    }

    
   
   public int getAñosExperiencia(){
    return AñosExperiencia;
    }
    public void setdorsal(int AñosExperiencia){
    this.AñosExperiencia= AñosExperiencia;
    } 
    public String getTitulacion(){
    return Titulacion;
    }
    public void setTitulacion(String Titulacion){
    this.Titulacion= Titulacion;
    }
    public void DarMasaje(){
        System.out.println("Dar masaje");
        
    
    }
}
