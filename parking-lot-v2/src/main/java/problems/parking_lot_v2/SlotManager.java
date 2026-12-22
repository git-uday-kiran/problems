package problems.parking_lot_v2;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public final class SlotManager {

    private final Map<Integer, List<Slot>> slotsByFloor;

    public SlotManager() {
        slotsByFloor = Map.of();
    }

    public Optional<Slot> findNearestAvailableSlot(VehicleType vehicleType) {
        return Optional.empty();
    }
}
