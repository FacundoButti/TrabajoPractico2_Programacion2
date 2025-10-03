
package tp2java;

import java.util.Scanner;

public class Ejercicio6 {


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println(" Contador de Numeros Positivos, Negativos y Ceros ");

        int positivos = 0;
        int negativos = 0;
        int ceros = 0;

        for (int i = 1; i <= 10; i++) {
            System.out.print("Ingrese el número " + i + ": ");
            int num = scanner.nextInt();

            if (num > 0) {
                positivos++; 
            } else if (num < 0) {
                negativos++; 
            } else {
                ceros++;
            }
        }

        System.out.println("\nResultados:");
        System.out.println("Positivos: " + positivos);
        System.out.println("Negativos: " + negativos);
        System.out.println("Ceros: " + ceros);
        
        scanner.close();
    }
} 

