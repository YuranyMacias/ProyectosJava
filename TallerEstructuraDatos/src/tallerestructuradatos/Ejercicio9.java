 
/*Codificar en java un algoritmo que permita que un usuario digite precios de 
    productos sin que se pase de un presupuesto dado por cliente, imprimir el
    numero de productos que se han podido pagar.*/ 
package tallerestructuradatos;

import java.util.Scanner;

public class Ejercicio9 {

    public static void main(String[] args) {
   
        
        Scanner in = new Scanner (System.in);
        double presupuesto, precioProducto;
        int contadorProductos = 0;
        
        //1. Definir las variables
        System.out.println("Por favor, ingresar el presupuesto");
        presupuesto = in.nextDouble();
        
        //2.Ciclo que permite no pasarse del presupuesto
        while (presupuesto > 0 ){
            System.out.println("El saldo disponible es de.. $"+presupuesto);
            System.out.println("Ingresar precio del producto: ");
            precioProducto = in.nextDouble();
            
         // El producto esta dentro de los limites?
            if (precioProducto <= presupuesto){
                presupuesto -= precioProducto;
                contadorProductos++;
                System.out.println("Producto comprado ");
            }else{
                System.out.println("No tienes suficiente dinero para este producto");
                break;
            }
         
        }
        
        System.out.println("--------------------------");
        System.out.println("COMPRA FINAL");
        System.out.println("--------------------------");
        System.out.println("Total de productos comprados: "+contadorProductos);
        System.out.println("Dinero sobrante: $"+presupuesto);
    }
    
}
