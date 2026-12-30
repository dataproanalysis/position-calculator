package com.dataproanalysis.position;

public final class PositionCalculator {
    private PositionCalculator() {
    }

    public static Position calculate(
            double initialX,
            double initialY,
            double velocityX,
            double velocityY,
            double elapsedTime) {
        return new Position(
                advanceCoordinate(initialX, velocityX, elapsedTime),
                advanceCoordinate(initialY, velocityY, elapsedTime));
    }

    private static double advanceCoordinate(double initial, double velocity, double elapsedTime) {
        return initial + velocity * elapsedTime;
    }
}
