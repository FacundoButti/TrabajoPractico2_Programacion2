
package tp2java;

import java.util.Scanner;

public class Ejercicio8 {
    
    public static double calcularPrecioFinal(double precioBase, double impuestoPorcentaje, double descuentoPorcentaje) {
        
        double tasaImpuesto = impuestoPorcentaje / 100.0;
        double tasaDescuento = descuentoPorcentaje / 100.0;

        double montoImpuesto = precioBase * tasaImpuesto;
        double montoDescuento = precioBase * tasaDescuento;

        double precioFinal = precioBase + montoImpuesto - montoDescuento;
        
        return precioFinal;
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println(" Cálculo del Precio Final con impuesto y descuento ");
        
        System.out.print("Ingrese el precio base del producto: ");
        double precioBase = scanner.nextDouble();
        
        System.out.print("Ingrese el impuesto en porcentaje : ");
        double impuesto = scanner.nextDouble();
        
        System.out.print("Ingrese el descuento en porcentaje: ");
        double descuento = scanner.nextDouble();
        double precioFinal = calcularPrecioFinal(precioBase, impuesto, descuento);

        System.out.println("El precio final del producto es: " + precioFinal);
        
        scanner.close();
    }
}

