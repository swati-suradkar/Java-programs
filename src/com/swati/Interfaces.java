package com.swati;

interface ATM1 {
    void withdraw();
    void show();
}

class axis implements ATM1 {
    public void withdraw() 
    {
        System.out.println("Money withdraw successfully");
    }
    public void show() 
    {
        System.out.println("HELLO");
    }
}

public class Interfaces {
    public static void main(String[] args) {
        axis a = new axis();
        a.withdraw();
        
    }
}
