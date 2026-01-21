package com.payments;

import java.util.Scanner;

import com.model.Bitcoin;
import com.model.Paypal;
import com.model.Product;
import com.model.ShoppingCart;
import com.model.TarjetaDeCredito;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ShoppingCart cart = new ShoppingCart();
        cart.addProduct(new Product("camisa", 11000));
        cart.addProduct(new Product("Zapatos", 15000));
        // cart.checkout(new TarjetaDeCredito(123456));
        // cart.checkout(new Paypal("das12345"));
        // cart.checkout(new Bitcoin("1231dasdas2"));
        // menu de pago
        boolean salir = true;
        int opcion = 0;
        while (salir) {
            System.out.println("\nMenu:");
            System.out.println("1. Pagar con tarjeta de crédito");
            System.out.println("2. Pagar con PayPal");
            System.out.println("3. Pagar con Bitcoin");
            System.out.println("4. Ver productos en el carrito");
            System.out.println("5. Eliminar un producto del carrito");
            System.out.println("6. Salir");
            System.out.println("Seleccione una opción:");
            opcion = sc.nextInt();
            switch (opcion) {
                case 1:
                    cart.checkout(new TarjetaDeCredito(123456));
                    break;
                case 2:
                    cart.checkout(new Paypal("das12345"));
                    break;
                case 3:
                    cart.checkout(new Bitcoin("1231dasdas2"));
                    break;
                case 4:
                    System.out.println("Productos en el carrito:");
                    cart.displayProducts();
                    break;
                case 5:
                    System.out.println("Introduzca el nombre del producto a eliminar:");
                    String productName = sc.next();
                    cart.removeProductByName(productName);
                    break;
                case 6:
                    salir = false;
                    break;
                default:
                    System.out.println("Opción no válida");
                    break;
            }

        }
        sc.close();

    }
}