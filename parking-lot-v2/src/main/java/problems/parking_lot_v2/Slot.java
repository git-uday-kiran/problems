package problems.parking_lot_v2;

import lombok.Getter;

public final class Slot {

    @Getter
    private boolean available;
    private String occupiedId;

    private final VehicleType vehicleType;

    public Slot(VehicleType vehicleType) {
        this.vehicleType = vehicleType;
    }

    public synchronized String allocate(VehicleType vehicleType, ReceiptIdGenerator idGenerator) {
        this.available = false;
        this.occupiedId = idGenerator.generate();
        return this.occupiedId;
    }

    public synchronized void free(String id) {
        this.occupiedId = null;
        this.available = false;
    }

}
