package problems.elevator;

import java.util.List;

public final class Main {
    public static void main(String[] args) throws InterruptedException {
        System.out.println(" ---- Elevator ----");

        Floor groundFloor = new Floor(0);
        Floor firstFloor = new Floor(1);
        Floor secondFloor = new Floor(2);
        Floor thirdFloor = new Floor(3);
        Floor fourthFloor = new Floor(4);
        Floor fifthFloor = new Floor(5);

        ElevatorSystem system = prepareElevatorSystem(groundFloor, firstFloor, secondFloor, thirdFloor, fourthFloor, fifthFloor);

        for (int steps = 0; steps < 20; steps++) {

        }

    }

    private static ElevatorSystem prepareElevatorSystem(Floor groundFloor, Floor firstFloor, Floor secondFloor, Floor thirdFloor, Floor fourthFloor, Floor fifthFloor) {
        DirectionStrategy directionStrategy = new DefaultDirectionStrategy();
        List<Floor> floors = List.of(groundFloor, firstFloor, secondFloor, thirdFloor, fourthFloor, fifthFloor);

        List<Elevator> elevators = List.of(
                new Elevator(floors, groundFloor, directionStrategy),
                new Elevator(floors, secondFloor, directionStrategy)
        );
        return new ElevatorSystem(elevators);
    }
}
