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
        return calculate(
                new Position(initialX, initialY),
                new Velocity(velocityX, velocityY),
                elapsedTime);
    }

    public static Position calculate(Position initialPosition, Velocity velocity, double elapsedTime) {
        return new Position(
                advanceCoordinate(initialPosition.x(), velocity.x(), elapsedTime),
                advanceCoordinate(initialPosition.y(), velocity.y(), elapsedTime));
    }

    private static double advanceCoordinate(double initial, double velocity, double elapsedTime) {
        return initial + velocity * elapsedTime;
    }
}
