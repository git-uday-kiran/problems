package problems.parking_lot_v2;

public record Receipt(
        String id,
        long timestamp,
        int floor,
        VehicleType vehicleType
) {
    public void print() {
        System.out.println("Receipt:");
        System.out.println(" id = " + id);
        System.out.println(" timestamp = " + timestamp);
        System.out.println(" floor = " + floor);
        System.out.println(" vehicleType = " + vehicleType);
        System.out.println();
    }
}
