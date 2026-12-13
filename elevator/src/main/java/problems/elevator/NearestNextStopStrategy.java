package problems.elevator;

import java.util.Collection;
import java.util.Optional;

import static java.util.Objects.requireNonNullElse;

public final class NearestNextStopStrategy implements NextStopStrategy {
    @Override
    public Optional<Floor> nextStop(Floor currentFloor, Collection<Floor> upStops, Collection<Floor> downStops) {
        if (upStops.isEmpty() && downStops.isEmpty()) {
            return Optional.empty();
        }
        Floor upNearest = nearestFloor(currentFloor, upStops);
        Floor downNearest = nearestFloor(currentFloor, downStops);

        return Optional.ofNullable(getNearestFloor(currentFloor, upNearest, downNearest));
    }

    private static Floor nearestFloor(Floor fromFloor, Collection<Floor> floors) {
        Floor nearestFloor = null;
        for (Floor floor : floors) {
            nearestFloor = getNearestFloor(fromFloor, floor, nearestFloor);
        }
        return nearestFloor;
    }

    private static Floor getNearestFloor(Floor fromFloor, Floor floor1, Floor floor2) {
        if (floor1 == null || floor2 == null) {
            return requireNonNullElse(floor1, floor2);
        }
        return distance(fromFloor, floor1) < distance(fromFloor, floor2) ? floor1 : floor2;
    }

    private static int distance(Floor floor1, Floor floor2) {
        return Math.abs(floor1.number() - floor2.number());
    }
}
