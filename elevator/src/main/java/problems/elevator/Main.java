package problems.elevator;

import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;

public final class Main {
    public static void main(String[] args) throws InterruptedException {
        Floor groundFloor = new Floor(0);
        Floor firstFloor = new Floor(1);
        Floor secondFloor = new Floor(2);
        Floor thirdFloor = new Floor(3);
        Floor fourthFloor = new Floor(4);
        Floor fifthFloor = new Floor(5);

        ElevatorSystem system = prepareElevatorSystem(groundFloor, firstFloor, secondFloor, thirdFloor, fourthFloor, fifthFloor);

        for (int steps = 0; steps < 10; steps++) {
            if (steps == 0 || steps == 3) {
                int person = steps;
                Consumer<Floor> onPickup = floor -> System.out.println("Elevator arrived on floor " + floor.number() + " for person: " + person + "\n");
                Consumer<Floor> onDrop = floor -> System.out.println("Elevator stopped at floor " + floor.number() + " for person: " + person + "\n");
                system.take(firstFloor, secondFloor, onPickup, onDrop);
            }
            system.step();
            system.printStatus();
            sleep(1);
        }

    }

    private static void sleep(int seconds) {
        try {
            TimeUnit.SECONDS.sleep(seconds);
        } catch (InterruptedException ignored) {
        }
    }

    private static ElevatorSystem prepareElevatorSystem(Floor groundFloor, Floor firstFloor, Floor secondFloor, Floor thirdFloor, Floor fourthFloor, Floor fifthFloor) {
        DirectionStrategy directionStrategy = new DefaultDirectionStrategy();
        List<Floor> floors = List.of(groundFloor, firstFloor, secondFloor, thirdFloor, fourthFloor, fifthFloor);

        int personsCapacity = 1;
        List<Elevator> elevators = List.of(
//                new Elevator(floors, groundFloor, directionStrategy, personsCapacity),
                new Elevator(floors, secondFloor, directionStrategy, personsCapacity)
        );
        return new ElevatorSystem(elevators);
    }
}
