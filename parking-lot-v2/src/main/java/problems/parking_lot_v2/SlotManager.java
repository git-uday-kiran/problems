package problems.parking_lot_v2;

import java.util.*;

public final class SlotManager {

    private final TreeMap<Integer, List<Slot>> slotsByFloor;

    public SlotManager() {
        slotsByFloor = new TreeMap<>(Comparator.naturalOrder());
    }

    public void registerNewSlot(int floor, VehicleType vehicleType) {
        Slot slot = new Slot(floor, vehicleType);
        slotsByFloor.putIfAbsent(floor, new ArrayList<>());
        slotsByFloor.get(floor).add(slot);
    }

    public Optional<Slot> findNearestAvailableSlot(VehicleType vehicleType) {
        for (Map.Entry<Integer, List<Slot>> floorSlots : slotsByFloor.entrySet()) {
            List<Slot> slots = floorSlots.getValue();
            System.out.println("slots = " + slots);
            for (Slot slot : slots) {
                if (slot.isAvailable() && slot.isSupported(vehicleType)) {
                    return Optional.of(slot);
                }
            }
        }
        return Optional.empty();
    }
}
