package tallerestructuradatos;

import java.util.Scanner;

public class Ejercicio1 {

    public static void main(String[] args) {
     //Calcular e imprimir el nuevo salario de un empleado si el incremento 
    //para este año es del 10% sobre el salario anterior.Imprimir el incremento.
    
    //Permite la lectura de la variable que ingrese el usuario
    Scanner in = new Scanner (System.in);
    //Se declaran las variables
    double salarioAnterior, incremento, nuevoSalario;
    
    System.out.println("Ingrese el salario anterior del empleado: ");
    salarioAnterior = in.nextDouble();
    
    //proceso
    incremento = salarioAnterior * 0.10;
    nuevoSalario = salarioAnterior + incremento;
    
    //Resultados/salida del proceso
        System.out.println("----------------------------------------");
        System.out.println("El valor del incremento es: $"+incremento);
        System.out.println("----------------------------------------");
        System.out.println("El nuevo salario es de: "+nuevoSalario);
        System.out.println("----------------------------------------");
        
    }
    
}
