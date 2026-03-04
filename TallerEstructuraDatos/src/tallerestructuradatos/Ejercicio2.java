
package tallerestructuradatos;

import java.util.Scanner;

public class Ejercicio2{

    public static void main(String[] args) {
        /*Calcular la nota definitiva de un estudiante en la asignatura algoritmos, 
        si tiene los siguientes porcentajes en cada nota: un examen que vale un 20%, 
        un taller que vale un 30% y un final que corresponden al 50%.
        */  
        Scanner in = new Scanner(System.in);
        double notaExamen, notaTaller, notaFinal, notaDefinitiva=0;
        System.out.println("Digite la nota del examen");
        notaExamen= in.nextDouble();
         System.out.println("Digite la nota del taller");
        notaTaller= in.nextDouble();
         System.out.println("Digite la nota final");
        notaFinal= in.nextDouble();
        
        // calcular la nota definitiva
        notaDefinitiva=((notaExamen * 0.20) + (notaTaller * 0.30) + (notaFinal * 0.50));
        System.out.println("la nota definitiva de un estudiante en la asignatura"
                + " de agoritmos es " +notaDefinitiva );
        
    }   
}
