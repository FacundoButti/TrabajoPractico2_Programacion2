
package tp2java;

import java.util.Scanner;

public class Ejercicio9 {

    public static double calcularCostoEnvio(double peso, String zona) {
        double costoPorKg;

        if (zona.equalsIgnoreCase("Nacional")) {
            costoPorKg = 5.0; 
        } else if (zona.equalsIgnoreCase("Internacional")) {
            costoPorKg = 10.0; 
        } else {
            System.out.println("Zona de envío no reconocida. Costo de envío es 0.");
            return 0.0;
        }

        return peso * costoPorKg;
    }

    public static double calcularTotalCompra(double precioProducto, double costoEnvio) {
        return precioProducto + costoEnvio;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println(" Total de Compra ");
        
        System.out.print("Ingrese el precio del producto: ");
        double precioProducto = scanner.nextDouble();
        
        System.out.print("Ingrese el peso del paquete en kg: ");
        double peso = scanner.nextDouble();
        
        System.out.print("Ingrese la zona de envío (Nacional/Internacional): ");
        String zona = scanner.next();

        double costoEnvio = calcularCostoEnvio(peso, zona);
        System.out.println("El costo de envío es: " + costoEnvio);

        double totalPagar = calcularTotalCompra(precioProducto, costoEnvio);
        
        System.out.println("El total a pagar es: " + totalPagar);
        
        scanner.close();
    }
}


