package problems.elevator;

import java.util.List;
import java.util.concurrent.TimeUnit;

public final class ElevatorSystem implements Runnable {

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

    public void take(Person person, Floor toFloor) {
        for (Elevator elevator : elevators) {
            if (elevator.isStoppedAt(person.getFloor())) {
                elevator.addStop(toFloor, person::setFloor);
                return;
            }
        }
    }

    public void waitForElevator(Person person) throws InterruptedException {
        while (true) {
            for (Elevator elevator : elevators) {
                if (elevator.isStoppedAt(person.getFloor())) {
                    return;
                }
            }
            TimeUnit.SECONDS.sleep(1);
        }
    }

    @Override
    public void run() {
        elevators.forEach(Thread.ofPlatform()::start);
    }
}
