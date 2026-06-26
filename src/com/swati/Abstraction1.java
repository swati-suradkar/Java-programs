package com.swati;

abstract class Payment {
    abstract void pay();
}

class UPIPayment extends Payment {
    void pay() {
        System.out.println("Payment Successful through UPI.");
    }
}

public class Abstraction1 {
    public static void main(String[] args) {
        Payment p = new UPIPayment();
        p.pay();
    }
}