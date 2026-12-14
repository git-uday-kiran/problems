package problems.elevator;

import java.util.*;
import java.util.function.Consumer;

public class Elevator {

    private final TreeSet<Floor> stops;
    private final Map<Floor, List<Consumer<Floor>>> stopCallbacks;

    private final List<Floor> floors;
    private Direction direction;
    private int currentFloorIndex;

    public Elevator(List<Floor> floors, Floor currentFloor) {
        this.stops = new TreeSet<>();
        this.stopCallbacks = new HashMap<>();

        this.floors = floors;
        this.direction = Direction.IDLE;
        this.currentFloorIndex = floors.indexOf(currentFloor);

        if (currentFloorIndex == -1) {
            throw new IllegalStateException("Floor " + currentFloor + " does not exist");
        }
    }

    public void addStop(Floor floor, Consumer<Floor> stopCallback) {
        stops.add(floor);
        stopCallbacks.putIfAbsent(floor, new ArrayList<>());
        stopCallbacks.get(floor).add(stopCallback);
    }

    public void step() {
        if (stops.contains(floors.get(currentFloorIndex))) {
            stops.remove(floors.get(currentFloorIndex));
            stoppedAt(floors.get(currentFloorIndex));
            return;
        }

        Direction nextDirection = nextDirection();
        switch (nextDirection) {
            case IDLE -> {
            }
            case GOING_UP -> currentFloorIndex++;
            case GOING_DOWN -> currentFloorIndex--;
        }
        direction = nextDirection;
    }

    private Direction nextDirection() {
        throw new UnsupportedOperationException();
    }

    private void stoppedAt(Floor floor) {
        stopCallbacks.getOrDefault(floor, List.of()).forEach(consumer -> consumer.accept(floor));
    }
}
