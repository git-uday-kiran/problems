package problems.elevator;

import java.util.List;
import java.util.concurrent.TimeUnit;

public final class Main {
    public static void main(String[] args) throws InterruptedException {
        System.out.println(" ---- Elevator ----");

        Floor groundFloor = new Floor(0);
        Floor firstFloor = new Floor(1);
        Floor secondFloor = new Floor(2);
        Floor thirdFloor = new Floor(3);
        Floor fourthFloor = new Floor(4);
        Floor fifthFloor = new Floor(5);

        ElevatorSystem elevatorSystem = prepareElevatorSystem(groundFloor, firstFloor, secondFloor, thirdFloor, fourthFloor, fifthFloor);
        elevatorSystem.run();

        Person person = new Person(elevatorSystem);
        person.setFloor(secondFloor);
        person.clickUp();
        person.waitForElevator();
        person.clickFloor(fourthFloor);

        TimeUnit.SECONDS.sleep(10);
        System.out.println("person.getFloor() = " + person.getFloor());
    }

    private static ElevatorSystem prepareElevatorSystem(Floor groundFloor, Floor firstFloor, Floor secondFloor, Floor thirdFloor, Floor fourthFloor, Floor fifthFloor) {
        List<Floor> floors = List.of(groundFloor, firstFloor, secondFloor, thirdFloor, fourthFloor, fifthFloor);
        NearestNextStopStrategy nextStopStrategy = new NearestNextStopStrategy();
        List<Elevator> elevators = List.of(
                new Elevator(1, groundFloor, nextStopStrategy),
                new Elevator(2, secondFloor, nextStopStrategy)
        );
        return new ElevatorSystem(floors, elevators);
    }
}
