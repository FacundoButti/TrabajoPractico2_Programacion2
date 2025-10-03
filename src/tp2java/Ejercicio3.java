
package tp2java;

import java.util.Scanner;


public class Ejercicio3 {
    
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        
        System.out.println(" Clasificación de Edad ");
        System.out.print("Ingrese su edad: ");
        
        int edad = scanner.nextInt();
        
        String etapa;

        if (edad < 12) {
            etapa = "Niño";
        } else if (edad >= 12 && edad <= 17) {
            etapa = "Adolescente";
        } else if (edad >= 18 && edad <= 59) {
            etapa = "Adulto";
        } else {
            etapa = "Adulto mayor";
        }

        System.out.println("Eres un " + etapa + ".");
        
        scanner.close();
    }
}

