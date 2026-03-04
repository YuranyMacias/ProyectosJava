/* En la facultad de ingeniería de Ucompensar existen n programas cada uno con 
x semestres y z materias por semestre, codificar en java un algoritmo para
determinar el semestre y el programa con el mayor y el menor número de materias,
hallar el total de las materias que existen en la facultad. 
 */
package tallerestructuradatos;

import java.util.Scanner;

public class Ejercicio8 {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        int nProgramas, xSemestres, zMaterias;
        int totalMaterias = 0;
        //mayor/menor número de materias encontrado
        int mayor = 0, menor = 0;
        int programaMayor = 0, semestreMayor = 0;
        int programaMenor = 0, semestreMenor = 0;

        System.out.print("Ingrese cantidad de programas: ");
        nProgramas = in.nextInt();

        boolean primero = true; // controla la primera lectura

        for (int p = 1; p <= nProgramas; p++) {
            
            // programas-semestre
            System.out.print("Ingrese número de semestres del programa " + p + ": ");
            xSemestres = in.nextInt();

            for (int s = 1; s <= xSemestres; s++) {
                
                // programa-semestre-materia
                System.out.print("Ingrese materias del semestre "
                        + s + " del programa " + p + ": ");
                zMaterias = in.nextInt();

                // total de materias de la facultad
                totalMaterias += zMaterias;

                // inicializar mayor y menor con el primer dato
                if (primero) {
                    mayor = zMaterias;
                    menor = zMaterias;
                    // p, es la primera vuelta del for de programas
                    programaMayor = p;
                    semestreMayor = s;
                    programaMenor = p;
                    semestreMenor = s;
                    primero = false;
                } else {

                    if (zMaterias > mayor) {
                        mayor = zMaterias;
                        // p es programa actual con mas numero de materias.
                        // Programa 2, Semestre 6
                        programaMayor = p;
                        semestreMayor = s;
                    }

                    if (zMaterias < menor) {
                        menor = zMaterias;
                        programaMenor = p;
                        semestreMenor = s;
                    }
                }
            }
            System.out.println("---");
        }

        System.out.println("Total materias en la facultad: " + totalMaterias);

        System.out.println("Mayor número de materias: " + mayor
                + " (Programa " + programaMayor
                + ", Semestre " + semestreMayor + ")");

        System.out.println("Menor número de materias: " + menor
                + " (Programa " + programaMenor
                + ", Semestre " + semestreMenor + ")");
    }

}
