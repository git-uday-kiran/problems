package problems.elevator;

import java.util.TreeSet;

public final class DefaultDirectionStrategy implements DirectionStrategy {
    @Override
    public Direction nextDirection(Elevator elevator) {
        Floor currentFloor = elevator.getCurrentFloor();
        TreeSet<Floor> stops = elevator.getStops();
        Direction direction = elevator.getDirection();

        boolean higherPresent = stops.higher(currentFloor) != null;
        boolean lowerPresent = stops.lower(currentFloor) != null;

        return switch (direction) {
            case IDLE, GOING_UP -> {
                if (higherPresent) {
                    yield Direction.GOING_UP;
                } else if (lowerPresent) {
                    yield Direction.GOING_DOWN;
                } else {
                    yield Direction.IDLE;
                }
            }
            case GOING_DOWN -> {
                if (lowerPresent) {
                    yield Direction.GOING_DOWN;
                } else if (higherPresent) {
                    yield Direction.GOING_UP;
                } else {
                    yield Direction.IDLE;
                }
            }
        };
    }
}
