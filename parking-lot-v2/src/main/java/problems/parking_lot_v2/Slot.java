package problems.parking_lot_v2;

import lombok.Getter;

import java.util.Objects;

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
        if (!isSupported(vehicleType)) {
            throw new ParkingLotV2Exception("Slot is not supported for:" + vehicleType);
        }

        this.available = false;
        this.occupiedId = idGenerator.generate();
        return this.occupiedId;
    }

    public synchronized void free(String id) {
        if (!isOccupiedBy(id)) {
            throw new ParkingLotV2Exception("Slot is not occupied by:" + id);
        }
        this.occupiedId = null;
        this.available = false;
    }

    public boolean isSupported(VehicleType vehicleType) {
        return this.vehicleType.equals(vehicleType);
    }

    public boolean isOccupiedBy(String id) {
        return Objects.equals(this.occupiedId, id);
    }

}
