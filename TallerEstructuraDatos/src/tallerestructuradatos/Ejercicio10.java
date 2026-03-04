/*
Crea un programa en el que la computadora genere un número aleatorio entre 1 y 100. El 
usuario debe adivinarlo. El ciclo while seguirá pidiendo intentos hasta que el usuario acierte, o 
llegue a n intentos, imprimir el número de intentos.
*/
package tallerestructuradatos;
 
import java.util.Scanner;
 
public class Ejercicio10 {
 
    public static void main(String[] args) {
        int noculto,numusu=0,sw=1,cont=0, intentos=0;
        noculto = (int)(Math.random()*100);
         Scanner in = new Scanner(System.in);
         
         System.out.println("Digite cantidad de intentos");
         intentos = in.nextInt();
       while(sw==1){  
         System.out.println("Digite número a encontrar");
         numusu=in.nextInt();
         cont++;
         if(noculto<numusu){
             System.out.println("El número está por debajo");
         }
         if(noculto>numusu){
             System.out.println("El número esta por arriba");
         }
         if(noculto==numusu){
             System.out.println("Encontraste el número...."+noculto);
             System.out.println("realizo "+cont+ " intentos");
             sw=0;
         }
         if(cont==intentos){
             System.out.println("Ha llegado al número de "+cont +" intentos...el número era....."+noculto);
               sw=0;
         }
       }  
    }
}