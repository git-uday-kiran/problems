package problems.parking_lot_v2;

public class Main {
    public static void main(String[] args) {
        System.out.println(" ---- Parking Lot V2 ---- ");

        ParkingLot parkingLot = new ParkingLot();
        Receipt receipt = parkingLot.park(VehicleType.BIKE);

    }
}
