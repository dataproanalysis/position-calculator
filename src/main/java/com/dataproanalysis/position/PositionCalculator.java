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
                initialX + velocityX * elapsedTime,
                initialY + velocityY * elapsedTime);
    }
}
