
package com.calculator;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PerimeterCalculatorTest {

    PerimeterCalculator calculator = new PerimeterCalculator();

    @Test
    public void testSquare() {
        assertEquals(20.0, calculator.square(5), 0.0001);
    }

    @Test
    public void testRectangle() {
        assertEquals(18.0, calculator.rectangle(5, 4), 0.0001);
    }

    @Test
    public void testTriangle() {
        assertEquals(12.0, calculator.triangle(3, 4, 5), 0.0001);
    }

    @Test
    public void testCircle() {
        assertEquals(2 * Math.PI * 5,
                     calculator.circle(5), 0.0001);
    }
}
