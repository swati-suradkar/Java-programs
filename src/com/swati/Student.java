package com.swati;

public class Student {
    // Default constructor
    Student() {
        System.out.println("Default constructor called");
    }

    // Constructor with one parameter
    Student(String name) {
        System.out.println("Name: " + name);
    }

    // Constructor with two parameters
    Student(String name, int age) {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }

    public static void main(String[] args) {
        Student obj1 = new Student();
        Student obj2 = new Student("Swati", 22);
    }
}

