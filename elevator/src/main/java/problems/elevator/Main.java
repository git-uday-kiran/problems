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

        List<Floor> floors = List.of(groundFloor, firstFloor, secondFloor, thirdFloor, fourthFloor, fifthFloor);
        NearestNextStopStrategy nextStopStrategy = new NearestNextStopStrategy();
        List<Elevator> elevators = List.of(
                new Elevator(groundFloor, nextStopStrategy),
                new Elevator(secondFloor, nextStopStrategy)
        );
        ElevatorSystem elevatorSystem = new ElevatorSystem(floors, elevators);

        Person person = new Person(elevatorSystem);
        person.setFloor(secondFloor);
        person.clickUp();
        person.waitForElevator();
        person.clickFloor(fourthFloor);

        TimeUnit.SECONDS.sleep(5);
    }
}
