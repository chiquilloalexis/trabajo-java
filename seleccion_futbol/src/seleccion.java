/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author monty
 */
public class seleccion {
    protected int id;
    protected String Nombre;
    protected String Apellido;
    protected int Edad;
    
    public  seleccion(){
      
    }

    public seleccion(int id, String Nombre, String Apellido, int Edad) {
        this.id = id;
        this.Nombre = Nombre;
        this.Apellido = Apellido;
        this.Edad = Edad;
    }
    public int getid(){
    return id;
    }
    public void setid(int id){
    this.id= id;
    }
    public String getNombre(){
    return Nombre;
    }
    public void setid(String Nombre){
    this.Nombre= Nombre;
    }
    public String getApellido(){
    return Apellido;
    }
    public void setApellido(String Apellido){
    this.Apellido= Apellido;
    }
    public int getEdad(){
    return Edad;
    }
    public void setedad(int Edad){
    this.Edad= Edad;
    }
    
    public void viajar(){
        System.out.println("viajar");
        
    
    }
    public void concentrarse(){
        System.out.println("concentrarse");
        
    
    }
}
