package problems.elevator;

import java.util.ArrayList;
import java.util.List;

public class Elevator {

    private final List<Floor> upDestinations = new ArrayList<>();
    private final List<Floor> downDestinations = new ArrayList<>();

    public void addStop(Floor floor) {

    }

    public void addStop(Floor floor, StopDirection stopDirection) {
        switch (stopDirection) {
            case UP -> upDestinations.add(floor);
            case DOWN -> downDestinations.add(floor);
        }
    }

    public boolean isStoppedAt(Floor floor) {
        return false;
    }
}
