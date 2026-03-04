/*Se vende N camisas a P precio cada una. La tienda por temporada esta otorgando 
el 20% de descuento sobre el valor de las ventas. La tienda paga el 10% de comision
a sus vendedores sobre el valor que paga el cliente. Mostrar el valor de la venta,
el valor a pagar por el cliente y el valor de la comision del vendedor.*/

package tallerestructuradatos;

import java.util.Scanner;

public class Ejercicio3 {

    public static void main(String[] args) {
        
    
    //Lectura del valor ingresado por el usuario
     Scanner in = new Scanner (System.in);
     
    // Declarar variables
    int numCamisas;
    double valorUnitario, valorVenta, descuento, valorFinal, comision;
    
        System.out.println("Ingrese la cantidad de camisas vendidas: ");
        numCamisas = in.nextInt();
        
        System.out.println("Ingrese el precio de cada camisa: ");
        valorUnitario = in.nextDouble();
    
    valorVenta = numCamisas * valorUnitario;
    descuento = valorVenta * 0.20;
    valorFinal = valorVenta - descuento;
    comision = valorFinal * 0.10;
    
    //Salida del proceso 
        System.out.println("----------------------------------------");
        System.out.println("El valor total de la venta fue de: "+valorVenta);
        System.out.println("Descuento sobre la venta: "+ descuento);
        System.out.println("Total final con descuento: "+valorFinal);
        System.out.println("----------------------------------------");
        System.out.println("Comision del vendedor "+comision);
        System.out.println("----------------------------------------");
        
    }
    
}
