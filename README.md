# Position Calculator

A Java 17 and Maven project that calculates a 2D position from an initial position, constant velocity, and elapsed time:

```text
x = x0 + vx * t
y = y0 + vy * t
```

Negative elapsed time is rejected; zero is supported. `Position` and `Velocity` are immutable records.

## Run the tests

```sh
mvn --batch-mode clean test
```

GitHub Actions runs this command for every push and pull request.

## Example

```java
Position result = PositionCalculator.calculate(
        new Position(1.0, 2.0),
        new Velocity(3.0, 4.0),
        2.0);
// result is Position(7.0, 10.0)
```

## Red–Green–Refactor history

Each cycle is recorded as separate commits; the RED commit adds a test that fails, GREEN makes it pass, and REFACTOR improves the implementation without changing behavior.

| Cycle | Failing test (RED) | Passing implementation (GREEN) | Refactoring |
| --- | --- | --- | --- |
| 1. Position from coordinates, velocity, and time | [a9bac73](https://github.com/dataproanalysis/position-calculator/commit/a9bac73) | [35f635d](https://github.com/dataproanalysis/position-calculator/commit/35f635d) | [43eaa21](https://github.com/dataproanalysis/position-calculator/commit/43eaa21) — share coordinate advancement |
| 2. Typed `Position` and `Velocity` inputs | [b66ad2d](https://github.com/dataproanalysis/position-calculator/commit/b66ad2d) | [a3d917a](https://github.com/dataproanalysis/position-calculator/commit/a3d917a) | [fe67139](https://github.com/dataproanalysis/position-calculator/commit/fe67139) — make typed calculation the core API |
| 3. Reject negative elapsed time; allow zero | [4a47b19](https://github.com/dataproanalysis/position-calculator/commit/4a47b19) | [87b71a7](https://github.com/dataproanalysis/position-calculator/commit/87b71a7) | [d7317fc](https://github.com/dataproanalysis/position-calculator/commit/d7317fc) — isolate elapsed-time validation |
