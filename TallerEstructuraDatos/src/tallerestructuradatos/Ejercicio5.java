
/*Pedir login y usuario en donde el numero maximo de intentos para ingresar a 
un sistema sea de 4, imprimir un mensaje si se puede acceder, cuando usuario 
y contraseña sean correctas, si nó indicar que no se puede acceder al sistema.*/

package tallerestructuradatos;


import java.util.Scanner;

public class Ejercicio5 {

    public static void main(String[] args) {
  
    
    Scanner in = new Scanner (System.in);
    
    //1. Definir login
    String userCorrecto = "admin";
    String passCorrecta = "12345";
    
    //2. Variables
    String usuario, password;
    int intentos = 0;
    boolean accesoConcedido = false;
    
        System.out.println("----Ingreso al sistema----");
    
        //3. Ciclo de ingreso en contraseña-
        while (intentos < 4 && !accesoConcedido){
            //!(NOT)(mientras el acceso NO haya sido concedido)
            //&&(AND significa que ambas cosas deben ser ciertas)
            System.out.println("/Intento  "+(intentos + 1)+ "de 4");
            System.out.println("Usuario: ");
            usuario = in.next ();
            System.out.println("Contraseña..");
            password = in.next();
            
            //4. if para el login string
            if (usuario.equals(userCorrecto) && password.equals(passCorrecta)){
                accesoConcedido = true; 
                //equals (cuando se compara la variablr string)
            }else{
                intentos++;
                System.out.println("Datos incorrectos. Intente de nuevo.");
            }
        }
    
        //4. Mensaje final 
        if (accesoConcedido){
            System.out.println("-----------------------------------------");
            System.out.println("ACCESO CONCEDIDO");
            System.out.println("-----------------------------------------");
        }else{
            System.out.println("-----------------------------------------------------");
            System.out.println("ACCESO DENEGADO; el limite permitido ha sido superado");
            System.out.println("-----------------------------------------------------");
        }
     
        
    }
    
}       