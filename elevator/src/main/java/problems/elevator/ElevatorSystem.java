package problems.elevator;

import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Collectors;

public final class ElevatorSystem {

    private final List<Elevator> elevators;

    public ElevatorSystem(List<Elevator> elevators) {
        this.elevators = elevators;
    }

    public void take(Floor from, Floor to, Consumer<Floor> onPickup, Consumer<Floor> onDrop) {
        PickupDirection pickupDirection = resolvePickupDirection(from, to);
        Elevator elevator = assignElevatorForPickup(from, pickupDirection);
        elevator.addStop(from, onPickup.andThen(pickUpFloor -> elevator.addStop(to, onDrop)));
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
        elevators.forEach(Elevator::step);
    }
}
