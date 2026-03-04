/* Codificar en java un algoritmo que le pida al usuario digitar  números 
positivos hasta que se ingrese un número negativo, imprimir la cantidad de
números ingresados, indicando el número mayor y menor digitado, 
imprimir el promedio.
 */
package tallerestructuradatos;

import java.util.Scanner;

public class Ejercicio6 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int numero, numMayor = 0, numMenor = 0, contador = 0, acumulador = 0;
        double prom = 0;

        System.out.println("Ingrese un numero ");
        numero = in.nextInt();
        
        
        // asigno el primer numero digitado a la variable numMayor y numMenor.
        numMayor = numero;
        numMenor = numero;
        while (numero > 0) {

            if (numero > numMayor) {
                numMayor = numero;
            }
            if (numero < numMenor) {
                numMenor = numero;
            }
            
            // cuenta cuantos numeros se han ingresado
            contador++;
            // realiza la suma de numeros registrados para luego el prom.
            acumulador = acumulador + numero;
            
            System.out.println("Ingrese un numero ");
            numero = in.nextInt();
        }
        // podria elegir de primera opcion digital -1?
        //si lo dejo sin el double, la division sera entre enteros, por ende me
        // dara entero asi sea definido prom al principio diferente. 
        if ( contador == 0) {
             System.out.println("El primer numero ingresado es negativo");
        } else {
        prom = (double) acumulador / contador;
        
        System.out.println("Cantidad de numeros digitados..." + contador);
        System.out.println("El numero mayor es..." + numMayor);
        System.out.println("El numero menor es...." + numMenor);
        System.out.println("El promedio es..." + prom);
        }
    }

}
