
package com.calculator;

public class PerimeterCalculator {

    public double square(double side) {
        return 4 * side;
    }

    public double rectangle(double length, double breadth) {
        return 2 * (length + breadth);
    }

    public double triangle(double side1, double side2, double side3) {
        return side1 + side2 + side3;
    }

    public double circle(double radius) {
        return 2 * Math.PI * radius;
    }
}
