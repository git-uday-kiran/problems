package problems.parking_lot_v2;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;

public final class ParkingLot {

    private final ReceiptIdGenerator idGenerator;
    private final Map<VehicleType, ReentrantLock> locksByVehicleType;

    public ParkingLot() {
        this.idGenerator = new ReceiptIdGenerator();
        this.locksByVehicleType = new ConcurrentHashMap<>();

        for (VehicleType vehicleType : VehicleType.values()) {
            locksByVehicleType.put(vehicleType, new ReentrantLock());
        }
    }

    public Receipt park(VehicleType vehicleType) {

        return null;
    }

}
