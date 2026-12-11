
package com.calculator;

public class AreaCalculator {

    public double circle(double radius) {
        return 3.14 * radius * radius;
    }

    public double rectangle(double length, double width) {
        return length * width;
    }

    public double square(double side) {
        return side * side;
    }

    public double triangle(double base, double height) {
        return 0.5 * base * height;
    }
}
