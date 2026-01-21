package com.model;

import com.interfaces.Payment;

public class TarjetaDeCredito implements Payment {
    private int carNumber;

    public TarjetaDeCredito(int carNumber) {
        this.carNumber = carNumber;
    }

    @Override
    public void pay(int amount) {

        System.out.println("Pagando con tarjeta de credito: " + amount);
    }

}
