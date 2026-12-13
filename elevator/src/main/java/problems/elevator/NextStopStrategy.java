package problems.elevator;

import java.util.Collection;
import java.util.Optional;

public interface NextStopStrategy {
    Optional<Floor> nextStop(Floor currentFloor, Collection<Floor> upStops, Collection<Floor> downStops);
}
