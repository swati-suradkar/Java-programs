package com.swati;

// Compile-time polymorphism
// Method overloading
class Calculate {
    void area(int side) {
        int squareArea = side * side;
        System.out.println("square  = " + squareArea);
    }

    void area(int length, int breadth) {
        int rectangleArea = length * breadth;
        System.out.println("rectangle  = " + rectangleArea);
    }
}

public class AreaCalculator {
    public static void main(String[] args) {
        Calculate c = new Calculate();  
        c.area(5);                      
        c.area(10, 4);                  
    }
}
