package com.swati;

abstract class Notification {
    abstract void sendMessage();
}

class EmailNotification extends Notification {
    void sendMessage() {
        System.out.println("Email Notification Sent.");
    }
}

class SMSNotification extends Notification {
    void sendMessage() {
        System.out.println("SMS Notification Sent.");
    }
}

public class Polymorphism3 {
    public static void main(String[] args) {

        Notification n1 = new EmailNotification();
        Notification n2 = new SMSNotification();

        n1.sendMessage();
        n2.sendMessage();
    }
}