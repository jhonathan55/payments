package com.model;

import com.interfaces.Payment;

public class Bitcoin implements Payment {
    private String walletAddres;

    public Bitcoin(String walletAddres) {
        this.walletAddres = walletAddres;
    }

    @Override
    public void pay(int amount) {
        // TODO Auto-generated method stub
        System.out.println("Pagando con Bitcoin: " + amount);
    }

}
