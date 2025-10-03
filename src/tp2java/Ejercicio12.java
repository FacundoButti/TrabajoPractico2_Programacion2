
package tp2java;


public class Ejercicio12 {

    public static void main(String[] args) {
        
        System.out.println(" Tabla de precios originales y modificados ");

        double[] precios = {199.99, 299.5, 149.75, 399.0, 89.99};
        
        System.out.println("\nPrecios originales:");
        
        for (double precio : precios) {
            System.out.println("Precio: $" + precio);
        }

        int indiceAModificar = 2; 
        double nuevoPrecio = 129.99;
        
        precios[indiceAModificar] = nuevoPrecio;
        
        System.out.println("\nPrecios modificados:");
        
        for (double precio : precios) {
            System.out.println("Precio: $" + precio);
        }
    }
}

