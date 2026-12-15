package problems.elevator;

import lombok.Getter;

import java.util.*;
import java.util.function.Consumer;

public class Elevator {

    @Getter
    private final TreeSet<Floor> stops;
    private final Map<Floor, List<Consumer<Floor>>> stopCallbacks;

    private int currentFloorIndex;
    private final List<Floor> floors;

    @Getter
    private Direction direction;
    private final DirectionStrategy directionStrategy;

    private final int personCapacity;

    public Elevator(List<Floor> floors, Floor currentFloor, DirectionStrategy directionStrategy, int personCapacity) {
        this.personCapacity = personCapacity;
        this.stops = new TreeSet<>();
        this.stopCallbacks = new HashMap<>();

        this.floors = floors;
        this.currentFloorIndex = floors.indexOf(currentFloor);

        this.direction = Direction.IDLE;
        this.directionStrategy = directionStrategy;

        if (currentFloorIndex == -1) {
            throw new IllegalStateException("Floor " + currentFloor + " does not exist");
        }
    }

    public Floor getCurrentFloor() {
        return floors.get(currentFloorIndex);
    }

    public int noOfFloors() {
        return floors.size();
    }

    public boolean doesOverweight(int noOfPersons) {
        return noOfPersons > personCapacity;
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

        Direction nextDirection = directionStrategy.nextDirection(this);
        switch (nextDirection) {
            case IDLE -> {
            }
            case GOING_UP -> currentFloorIndex++;
            case GOING_DOWN -> currentFloorIndex--;
        }
        direction = nextDirection;
    }

    private void stoppedAt(Floor floor) {
        executeCallbacks(floor);
    }

    private void executeCallbacks(Floor floor) {
        for (Consumer<Floor> consumer : stopCallbacks.getOrDefault(floor, List.of())) {
            consumer.accept(floor);
        }
        stopCallbacks.remove(floor);
    }

    public String currentStatus() {
        List<Integer> currentStops = getStops().stream().map(Floor::number).toList();
        return """
                Elevator: %d, Current Floor: %d, Direction: %s, Stops: %s""".formatted(this.hashCode(), getCurrentFloor().number(), getDirection(), currentStops);
    }
}
