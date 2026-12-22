package problems.parking_lot_v2;

import java.time.Clock;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;

public final class ParkingLot {

    private final Clock clock;
    private final SlotManager slotManager;
    private final ReceiptIdGenerator idGenerator;
    private final Map<VehicleType, ReentrantLock> locksByVehicleType;

    public ParkingLot(Clock clock, SlotManager slotManager) {
        this.clock = clock;
        this.slotManager = slotManager;
        this.idGenerator = new ReceiptIdGenerator();
        this.locksByVehicleType = new ConcurrentHashMap<>();

        for (VehicleType vehicleType : VehicleType.values()) {
            locksByVehicleType.put(vehicleType, new ReentrantLock());
        }
    }

    public Receipt park(VehicleType vehicleType) {
        ReentrantLock lock = locksByVehicleType.get(vehicleType);
        lock.lock();
        try {
            Slot slot = slotManager.findNearestAvailableSlot(vehicleType).orElseThrow(() -> new ParkingLotV2Exception("Slot is not available for: " + vehicleType));
            String allocatedId = slot.allocate(vehicleType, idGenerator);
            long timestamp = clock.millis();
            return new Receipt(allocatedId, timestamp, slot.getFloor());
        } finally {
            lock.unlock();
        }
    }

}
