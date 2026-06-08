/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Laboratorio
 */
public class Productos{
   
    //constructor 
    public Productos(){
    }
        
        //atributos 
        private String nombre;
        private double precio;
        
        //SETTERS   
        public void setNombre(String nom){
            this.nombre=nom;
        }
        public void setPrecio(double precio){
           if(precio<0){
           System.out.println("precio inavlido");
           }
           else{
               this.precio= precio;
           }
         
}
        //GETTERS
        public String getNombre(){
            return this.nombre;
        }
        public double getPrecio(){
            return this.precio;
        }
        
        public void descuento(){
            double dcto;
            if(this.precio>20000){
                dcto = this.precio *0.10;
                System.out.println("tiene un descuento de: "+dcto+ "pesos");           
            }
            else{
                System.out.println("lo siento, no tiene descuento");
            }
        }
        
        
        
        
        
        
}
    
    

    
    
    
    
    
    

