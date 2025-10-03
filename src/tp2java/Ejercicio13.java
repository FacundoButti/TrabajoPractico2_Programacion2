
package tp2java;

public class Ejercicio13 {
    public static void imprimirArrayRecursivo(double[] arr, int indice) {
        
        if (indice >= arr.length) {
            return;
        }

        System.out.println("Precio: $" + arr[indice]);

        imprimirArrayRecursivo(arr, indice + 1);
    }

    public static void main(String[] args) {
        
        System.out.println(" Impresión recursiva de arrays antes y después de modificar un elemento ");

        double[] precios = {199.99, 299.5, 149.75, 399.0, 89.99};
        
        System.out.println("\nPrecios originales:");

        imprimirArrayRecursivo(precios, 0); 

        int indiceAModificar = 2; 
        double nuevoPrecio = 129.99;
        precios[indiceAModificar] = nuevoPrecio;
        
        System.out.println("\nPrecios modificados:");

        imprimirArrayRecursivo(precios, 0); 
    }
}

