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


    public int noOfAvailableSlots(VehicleType vehicleType) {
        int count = 0;
        for (Map.Entry<Integer, List<Slot>> floorSlots : slotsByFloor.entrySet()) {
            List<Slot> slots = floorSlots.getValue();
            for (Slot slot : slots) {
                if (slot.isAvailable() && slot.isSupported(vehicleType)) {
                    count++;
                }
            }
        }
        return count;
    }

    public Optional<Slot> findNearestAvailableSlot(VehicleType vehicleType) {
        for (Map.Entry<Integer, List<Slot>> floorSlots : slotsByFloor.entrySet()) {
            List<Slot> slots = floorSlots.getValue();
            for (Slot slot : slots) {
                if (slot.isAvailable() && slot.isSupported(vehicleType)) {
                    return Optional.of(slot);
                }
            }
        }
        return Optional.empty();
    }

    public Optional<Slot> findSlotByOccupiedId(String id) {
        for (Map.Entry<Integer, List<Slot>> floorSlots : slotsByFloor.entrySet()) {
            List<Slot> slots = floorSlots.getValue();
            for (Slot slot : slots) {
                if (slot.isOccupiedBy(id)) {
                    return Optional.of(slot);
                }
            }
        }
        return Optional.empty();
    }
}
