/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author Laboratorio
 */

//importar 
import java.util.Scanner;

public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        //defifnir variables
        String nombreProducto;
        double Valor, prom; 
       
        //instanciar o cear obj
        Scanner leer = new Scanner(System.in);
        Productos tech = new Productos();
        Productos tech1 = new Productos();
        
        //Entrada de datos
        System.out.println("ingrese el nombre del producto: ");
        nombreProducto=leer.nextLine();
        tech.setNombre(nombreProducto);
        
        System.out.println("ingrese el precio del producto: ");
        Valor=leer.nextDouble();
        tech.setPrecio(Valor);
      
        //salida de datos
        System.out.println("el nombre del producto es: "+tech.getNombre());
        System.out.println("el precio del producto es: "+tech.getPrecio());
        
        //descuento
        tech.descuento();
    
        
        leer.nextLine();
        
        
        
        //producto 2
        System.out.println("ingrese el nombre del prodcuto: ");
        nombreProducto=leer.nextLine();
        tech1.setNombre(nombreProducto);
        
        System.out.println("ingrese el precio del preducto: ");
        Valor=leer.nextDouble();
        tech1.setPrecio(Valor);
        
        System.out.println("el nombre del producto es:"+tech1.getNombre());
        System.out.println("el valor del producto es:"+tech1.getPrecio());
        
        //calcular prom
        prom=(tech.getPrecio()+tech1.getPrecio())/2;
        System.out.println("el promedio del valor es: "+prom);
        
        
    }
        
        
    
}
     