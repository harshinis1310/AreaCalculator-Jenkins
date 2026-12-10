
package com.calculator;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class AreaCalculatorTest {

    AreaCalculator calc = new AreaCalculator();

    @Test
    public void testCircle() {
        assertEquals(78.5, calc.circle(5), 0.01);
    }

    @Test
    public void testRectangle() {
        assertEquals(20, calc.rectangle(5, 4), 0.01);
    }

    @Test
    public void testSquare() {
        assertEquals(25, calc.square(5), 0.01);
    }

    @Test
    public void testTriangle() {
        assertEquals(20, calc.triangle(8, 5), 0.01);
    }
}
