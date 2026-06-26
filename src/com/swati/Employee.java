package com.swati;

public class Employee {
    // Default constructor
   Employee() {
        System.out.println("Default constructor ");
    }

    // Constructor with one parameter
    Employee(String name) {
        System.out.println("Name: " + name);
    }

    // Constructor with two parameters
   Employee(String name, int salary) {
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }

    public static void main(String[] args) {
        Employee obj1 = new Employee();
        Employee obj2 = new Employee("Swati");
        Employee obj3 = new Employee("1000000");
    }
}

