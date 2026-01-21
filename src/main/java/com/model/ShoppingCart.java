package com.model;

import java.util.ArrayList;

import com.interfaces.Payment;

public class ShoppingCart {
    private ArrayList<Product> products = new ArrayList<>();

    public void addProduct(Product product) {
        products.add(product);
    }

    public void removeProduct(Product product) {
        products.remove(product);
    }

    // Método calculateTotal modificado utilizando reduce
    public int calculateTotal() {
        return products.stream()
                .map(Product::getPrice)
                .reduce(0, Integer::sum);
    }

    public void checkout(Payment paymentMethod) {
        if (products.isEmpty()) {
            System.out.println("No hay productos en el carrito.");
            return;
        }
        int amount = calculateTotal();
        paymentMethod.pay(amount);
    }

    // Método para eliminar un producto por nombre
    public void removeProductByName(String name) {
        products.removeIf(p -> p.getName().equalsIgnoreCase(name));
        System.out.println("Producto eliminado.");
    }

    public void displayProducts() {
        if (products.isEmpty()) {
            System.out.println("No hay productos en el carrito.");
        } else {
            products.forEach(product -> System.out.println(product.getName() + " - $" + product.getPrice()));
            int total = calculateTotal();
            System.out.println("Total del carrito: $" + total);
        }
    }

}
