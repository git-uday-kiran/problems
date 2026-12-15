package problems.elevator;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Collectors;

public final class ElevatorSystem {

    private final List<Elevator> elevators;
    private final List<Runnable> pendingTasks;
    private final Map<Elevator, Integer> elevatorLoads;

    public ElevatorSystem(List<Elevator> elevators) {
        this.elevators = elevators;
        this.pendingTasks = new CopyOnWriteArrayList<>();
        this.elevatorLoads = elevators.stream().collect(Collectors.toMap(Function.identity(), elevator -> 0));
    }

    public void take(Floor from, Floor to, Consumer<Floor> onPickup, Consumer<Floor> onDrop) {
        PickupDirection pickupDirection = resolvePickupDirection(from, to);
        Elevator elevator = assignElevatorForPickup(from, pickupDirection);
        if (elevator.doesOverweight(elevatorLoads.get(elevator) + 1)) {
            pendingTasks.add(() -> take(from, to, onPickup, onDrop));
        } else {
            elevator.addStop(from, onPickup.andThen(increaseLoad(elevator)).andThen(addStop(elevator, to, onDrop)));
        }
    }

    private Consumer<Floor> addStop(Elevator elevator, Floor to, Consumer<Floor> onDrop) {
        return (pickUpFloor -> elevator.addStop(to, onDrop.andThen(decreaseLoad(elevator))));
    }

    private Consumer<Floor> increaseLoad(Elevator elevator) {
        return (floor) -> elevatorLoads.merge(elevator, 1, Integer::sum);
    }

    private Consumer<Floor> decreaseLoad(Elevator elevator) {
        return (floor) -> elevatorLoads.merge(elevator, -1, Integer::sum);
    }

    public void printStatus() {
        String status = elevators.stream()
                .map(Elevator::currentStatus)
                .collect(Collectors.joining("\n"));
        System.out.println(" -------- ELEVATORS STATUS -----------");
        System.out.println(status);
        System.out.println();
    }

    private PickupDirection resolvePickupDirection(Floor from, Floor to) {
        return from.compareTo(to) <= 0 ? PickupDirection.UP : PickupDirection.DOWN;
    }

    private Elevator assignElevatorForPickup(Floor toFloor, PickupDirection pickupDirection) {
        Elevator minScoredElevator = elevators.getFirst();
        int minScore = score(minScoredElevator, toFloor, pickupDirection);

        for (Elevator elevator : elevators) {
            int score = score(elevator, toFloor, pickupDirection);
            if (score < minScore) {
                minScoredElevator = elevator;
                minScore = score;
            }
        }
        return minScoredElevator;
    }

    private int score(Elevator elevator, Floor floor, PickupDirection pickupDirection) {
        Direction direction = elevator.getDirection();
        int distance = distance(elevator.getCurrentFloor(), floor);

        if (direction == Direction.IDLE) {
            return distance;
        }
        boolean towards = (direction == Direction.GOING_UP && pickupDirection == PickupDirection.UP && floor.compareTo(elevator.getCurrentFloor()) > 0)
                || (direction == Direction.GOING_DOWN && pickupDirection == PickupDirection.DOWN && floor.compareTo(elevator.getCurrentFloor()) < 0);

        int penality = towards ? 0 : 2 * elevator.noOfFloors();
        return distance + penality;
    }

    private int distance(Floor from, Floor to) {
        return Math.abs(from.number() - to.number());
    }

    private enum PickupDirection {
        UP, DOWN
    }

    public void step() {
        pendingTasks.forEach(Runnable::run);
        elevators.forEach(Elevator::step);
    }
}
