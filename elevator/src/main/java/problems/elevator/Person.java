package problems.elevator;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@ToString
public final class Person {

    @Getter
    @Setter
    private Floor floor;

    private final ElevatorSystem elevatorSystem;

    public Person(ElevatorSystem elevatorSystem) {
        this.elevatorSystem = elevatorSystem;
    }

    public void clickUp() {
        elevatorSystem.clickUp(this);
    }

    public void clickDown() {
        elevatorSystem.clickDown(this);
    }

    public void waitForElevator() throws InterruptedException {
        elevatorSystem.waitForElevator(this);
    }

    public void clickFloor(Floor fourthFloor) {
        elevatorSystem.take(this, fourthFloor);
    }
}
