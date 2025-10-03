
package tp2java;

import java.util.Scanner;


public class Tp2Java {

  
    //EJERCICIO1
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Verificación de Año Bisiesto");
        System.out.print("Ingrese un año: ");
        
        
        int anio = scanner.nextInt();
        
        if ((anio % 4 == 0 && anio % 100 != 0) || (anio % 400 == 0)) {
            System.out.println("El año " + anio + " es bisiesto.");
        } else {
            System.out.println("El año " + anio + " no es bisiesto.");
        }
       
        scanner.close();
    }
}
    
    

