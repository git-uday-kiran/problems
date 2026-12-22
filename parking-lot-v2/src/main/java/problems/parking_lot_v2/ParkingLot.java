package problems.parking_lot_v2;

import java.time.Clock;
import java.time.Duration;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;

public final class ParkingLot {

    private final Clock clock;
    private final SlotManager slotManager;
    private final ReceiptIdGenerator idGenerator;
    private final Map<VehicleType, ReentrantLock> locksByVehicleType;
    private final PriceCalculator priceCalculator;

    private final Map<String, Receipt> receiptStorage;

    public ParkingLot(Clock clock, SlotManager slotManager, PriceCalculator priceCalculator) {
        this.clock = clock;
        this.slotManager = slotManager;
        this.priceCalculator = priceCalculator;
        this.idGenerator = new ReceiptIdGenerator();
        this.locksByVehicleType = new ConcurrentHashMap<>();
        this.receiptStorage = new ConcurrentHashMap<>();

        for (VehicleType vehicleType : VehicleType.values()) {
            locksByVehicleType.put(vehicleType, new ReentrantLock());
        }
    }

    public int noOfAvailableSlots(VehicleType vehicleType) {
        return slotManager.noOfAvailableSlots(vehicleType);
    }

    public Receipt park(VehicleType vehicleType) {
        ReentrantLock lock = locksByVehicleType.get(vehicleType);
        lock.lock();
        try {
            Slot slot = slotManager.findNearestAvailableSlot(vehicleType).orElseThrow(() -> new ParkingLotV2Exception("Slot is not available for: " + vehicleType));
            String allocatedId = slot.allocate(vehicleType, idGenerator);
            long timestamp = clock.millis();

            Receipt receipt = new Receipt(allocatedId, timestamp, slot.getFloor(), vehicleType);
            receiptStorage.put(allocatedId, receipt);
            return receipt;
        } finally {
            lock.unlock();
        }
    }

    public long unpark(String receiptId) {
        Slot slot = slotManager.findSlotByOccupiedId(receiptId).orElseThrow(() -> new ParkingLotV2Exception("Receipt ID is expired or not valid any more."));
        VehicleType vehicleType = slot.getVehicleType();
        Receipt receipt = receiptStorage.get(receiptId);

        ReentrantLock lock = locksByVehicleType.get(vehicleType);
        lock.lock();
        try {
            slot.free(receiptId);
            return calculatePrice(vehicleType, receipt);
        } finally {
            lock.unlock();
        }
    }

    private long calculatePrice(VehicleType vehicleType, Receipt receipt) {
        long parkedTimestamp = receipt.timestamp();
        long unparkedTimestamp = clock.millis();
        Duration parkedDuration = Duration.ofMillis(unparkedTimestamp - parkedTimestamp);
        return priceCalculator.calculate(vehicleType, parkedDuration);
    }

}
