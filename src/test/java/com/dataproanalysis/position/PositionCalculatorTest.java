package com.dataproanalysis.position;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PositionCalculatorTest {
    @Test
    void calculatesPositionFromInitialCoordinatesVelocityAndTime() {
        Position actual = PositionCalculator.calculate(1.0, 2.0, 3.0, 4.0, 2.0);

        assertEquals(new Position(7.0, 10.0), actual);
    }

    @Test
    void calculatesPositionFromTypedPositionAndVelocity() {
        Position actual = PositionCalculator.calculate(
                new Position(1.0, 2.0),
                new Velocity(3.0, 4.0),
                2.0);

        assertEquals(new Position(7.0, 10.0), actual);
    }
}
