
package tp2java;

import java.util.Scanner;


public class Ejercicio4 {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println(" Calculadora de Descuento según Categoría ");
        
        System.out.print("Ingrese el precio del producto: ");
        double precioBase = scanner.nextDouble();
        
        System.out.print("Ingrese la categoría del producto (A, B o C): ");
        String categoria = scanner.next().toUpperCase();

        double descuentoPorcentaje = 0.0;
        String porcentajeStr = "0%"; 
        
        switch (categoria) {
            case "A":
                descuentoPorcentaje = 0.10; 
                porcentajeStr = "10%";
                break;
            case "B":
                descuentoPorcentaje = 0.15; 
                porcentajeStr = "15%";
                break;
            case "C":
                descuentoPorcentaje = 0.20;
                porcentajeStr = "20%";
                break;      
        }

        double descuentoAplicado = precioBase * descuentoPorcentaje;
        double precioFinal = precioBase - descuentoAplicado;

        System.out.println("Precio original: " + precioBase);
        System.out.println("Descuento aplicado: " + porcentajeStr);
        System.out.println("Cantidad descontada: " + descuentoAplicado);
        System.out.println("Precio final: " + precioFinal);
        
        scanner.close();
    }
}

