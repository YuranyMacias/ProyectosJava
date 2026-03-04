    
/*Codificar en java un algoritmo que le pida al usuario digitar numeros positivos 
y repetir si ingresa uno negativo, el ciclo debe terminar cuando se ingrese el 
numero 9999, imprimir el numero que mas se repite y el numero de veces.*/
     
package tallerestructuradatos;

import java.util.Scanner;

public class Ejercicio7 {

    public static void main(String[] args) {

    Scanner in = new Scanner (System.in);
    //Espacio de 100 numeros 
    int[]listaNumeros = new int [100];
    int cantidadIngresada = 0;
    int num;
    
    //Arreglo- es decir el ciclo que permite la ejecucion de los numeros positivos
    while (cantidadIngresada < 100){
        System.out.println("Ingresar el numero positivos o 9999 para terminar el programa");
        num = in.nextInt();
        
        // break salir del ciclo
        if (num == 9999){
            break; 
        }
        if (num < 0){
            System.out.println("El numero ingresado debe ser positivo. Ingrese de nuevo");
            continue;
        }
        //se hace uso de un contador, que permita ir aumentando segun la necesidad, ademas de que el numero sera guardado en una posicion
        listaNumeros [cantidadIngresada] = num;
        cantidadIngresada++;
    }
    
    if (cantidadIngresada == 0) {
            System.out.println("No se ingresaron números.");
        } else {
            int moda = listaNumeros[0];
            int maxRepeticiones = 0;

            // Comparamos cada número guardado contra todos los demás
            for (int i = 0; i < cantidadIngresada; i++) {
                int contadorAuxiliar = 0;
                
                // toma un numero y con ese numero recorre todo el arreglo comparando y aumentando
                // el contador si encuentra uno igual.
                for (int j = 0; j < cantidadIngresada; j++) {
                    if (listaNumeros[i] == listaNumeros[j]) {
                        contadorAuxiliar++;
                    }
                }

                // Si este número se repite más que el récord actual, actualizamos
                if (contadorAuxiliar > maxRepeticiones) {
                    maxRepeticiones = contadorAuxiliar;
                    moda = listaNumeros[i];
                }
            }

            System.out.println(" RESULTADO ");
            System.out.println("El número que más se repite es: " + moda);
            System.out.println("Aparece " + maxRepeticiones + " veces.");
        }
        
    }
}
