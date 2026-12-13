package problems.elevator;

import lombok.Setter;

import java.util.Comparator;
import java.util.Optional;
import java.util.TreeSet;
import java.util.concurrent.TimeUnit;

public class Elevator implements Runnable {

    private final TreeSet<Floor> upStops = new TreeSet<>();
    private final TreeSet<Floor> downStops = new TreeSet<>(Comparator.reverseOrder());
    private final NextStopStrategy nextStopStrategy;

    @Setter
    private Floor currentFloor;
    private ElevatorStatus currentStatus;

    public Elevator(Floor currentFloor, NextStopStrategy nextStopStrategy) {
        this.currentFloor = currentFloor;
        this.nextStopStrategy = nextStopStrategy;
    }

    @Override
    public void run() {
        while (true) {
            switch (currentStatus) {
                case IDLE -> {
                    Optional<Floor> nextStop = nextStopStrategy.nextStop(currentFloor, upStops, downStops);
                    nextStop.ifPresent(this::moveTo);
                }
                case GOING_UP -> throw new IllegalStateException("Elevator is already moving up");
                case GOING_DOWN -> throw new IllegalStateException("Elevator is already moving down");
            }
            sleep(1);
        }
    }

    private synchronized void moveTo(Floor destinationFloor) {
        if (currentFloor.compareTo(destinationFloor) == 0) {
            return;
        }
        currentStatus = currentFloor.compareTo(destinationFloor) <= 0 ? ElevatorStatus.GOING_UP : ElevatorStatus.GOING_DOWN;
        sleep(2);
        upStops.remove(destinationFloor);
        downStops.add(destinationFloor);
        currentStatus = ElevatorStatus.IDLE;
        currentFloor = destinationFloor;
    }

    public void addStop(Floor floor) {
        switch (currentStatus) {
            case IDLE -> {
                if (currentFloor.compareTo(floor) <= 0) {
                    upStops.add(floor);
                } else {
                    downStops.add(floor);
                }
            }
            case GOING_UP -> upStops.add(floor);
            case GOING_DOWN -> downStops.add(floor);
        }
    }

    public void addStop(Floor floor, StopDirection stopDirection) {
        switch (stopDirection) {
            case UP -> upStops.add(floor);
            case DOWN -> downStops.add(floor);
        }
    }

    public boolean isStoppedAt(Floor floor) {
        return currentStatus == ElevatorStatus.IDLE && currentFloor.compareTo(floor) == 0;
    }

    private static void sleep(int seconds) {
        try {
            TimeUnit.SECONDS.sleep(seconds);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

}
