/*
    Codificar en java un algoritmo en donde el usuario ingresa código,
    nombre de producto, el precio y cantidades, hasta que existan los productos,
    el ciclo debe terminar cuando se asigne -1 a una variable, calcular el
    total del pedido y teniendo en cuenta el pago por parte del cliente, 
    calcular el  valor del cambio. 
 */
package tallerestructuradatos;

import java.util.Scanner;

public class Ejercicio4 {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        int codigo, cantidad = 0, continuar = 1;
        String nombre = "";
        double totalPedido = 0, pago, cambio, precio = 0, subtotal = 0;

        /* un do while por que se pide el pago y vueltas quiere decir que por lo 
         menos va a comprar un producto.*/
        do {
            System.out.println("");
            System.out.println("Ingreso nuevo producto");
            System.out.println("");
            
            System.out.println("Ingrese codigo del producto:");
            codigo = in.nextInt();

            System.out.println("Ingrese el nombre del producto ");
            nombre = in.next();

            System.out.println(" Ingrese precio del producto");

            precio = in.nextDouble();

            System.out.println("Ingrese cantidad ");
            cantidad = in.nextInt();

            // subtotal del producto actual por la cantidad
            subtotal = precio * cantidad;
            
            // total acumulado anterior mas el subtotal
            totalPedido = totalPedido + subtotal;
            
            /* aqui se aplica lo de -1 para saber si continua.
            habla de terminar el programa al asignar a una variable 
            pero no dice que variable por ende cree una nueva*/
            
            System.out.println("Desea Ingresar un nuevo producto ? ");            
            System.out.println(" 1 SI ");            
            System.out.println("-1 NO ");
            continuar = in.nextInt();
            
        } while (continuar != -1);
        
        System.out.println("El total a pagar es $ "+ totalPedido);
        System.out.println("Ingrese el pago del cliente ");
        pago = in.nextDouble();

        cambio = pago - totalPedido;

        System.out.println("El cambio es.. $" + cambio);

    }

}
