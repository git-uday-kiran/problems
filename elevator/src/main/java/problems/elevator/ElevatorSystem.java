package problems.elevator;

import java.util.List;

public final class ElevatorSystem {

    private final List<Elevator> elevators;

    public ElevatorSystem(List<Elevator> elevators) {
        this.elevators = elevators;
    }

    public void clickUp(Person person) {
    }

    public void clickDown(Person person) {
    }

    public void take(Person person, Floor toFloor) {
    }

    public void step() {
        elevators.forEach(Elevator::step);
    }
}
