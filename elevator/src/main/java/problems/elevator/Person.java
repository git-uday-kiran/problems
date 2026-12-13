package problems.elevator;

import lombok.Getter;
import lombok.Setter;

public class Person {

    @Getter
    @Setter
    private Floor floor;

    public void clickUp(ElevatorSystem elevatorSystem) {
        elevatorSystem.clickUp(this);
    }

    public void clickDown(ElevatorSystem elevatorSystem) {
        elevatorSystem.clickDown(this);
    }

}
