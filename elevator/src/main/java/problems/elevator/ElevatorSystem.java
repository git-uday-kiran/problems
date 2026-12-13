package problems.elevator;

import java.util.List;

public final class ElevatorSystem {

    private final List<Floor> floors;
    private final List<Elevator> elevators;

    public ElevatorSystem(List<Floor> floors, List<Elevator> elevators) {
        this.floors = floors;
        this.elevators = elevators;
    }

    public void clickUp(Person person) {
        for (Elevator elevator : elevators) {
            elevator.addStop(person.getFloor(), StopDirection.UP);
        }
    }

    public void clickDown(Person person) {
        for (Elevator elevator : elevators) {
            elevator.addStop(person.getFloor(), StopDirection.DOWN);
        }
    }

}
