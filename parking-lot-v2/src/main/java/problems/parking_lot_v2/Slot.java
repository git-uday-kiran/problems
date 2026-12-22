package problems.parking_lot_v2;

import lombok.Getter;

public final class Slot {

    @Getter
    private boolean available;
    private String occupiedId;

    @Getter
    private final int floor;
    @Getter
    private final VehicleType vehicleType;

    public Slot(int floor, VehicleType vehicleType) {
        this.available = true;
        this.occupiedId = null;
        this.floor = floor;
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

    public boolean isSupported(VehicleType vehicleType) {
        return this.vehicleType.equals(vehicleType);
    }

}
