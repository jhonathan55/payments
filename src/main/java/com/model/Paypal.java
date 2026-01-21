package com.model;

import com.interfaces.Payment;

public class Paypal implements Payment {
    private String emailId;

    public Paypal(String emailId) {
        this.emailId = emailId;
    }

    @Override
    public void pay(int amount) {
        // TODO Auto-generated method stub
        System.out.println("Pagando con Paypal: " + amount);
    }
}
