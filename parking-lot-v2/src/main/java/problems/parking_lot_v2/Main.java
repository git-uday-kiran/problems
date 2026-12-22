package problems.parking_lot_v2;

import java.time.Clock;
import java.util.function.Supplier;

public class Main {
    public static void main(String[] args) {
        System.out.println(" ---- Parking Lot V2 ---- ");

        Clock clock = Clock.systemUTC();
        SlotManager slotManager = new SlotManager();

        ParkingLot parkingLot = new ParkingLot(clock, slotManager);
        Receipt receipt = tryIt(() -> parkingLot.park(VehicleType.BIKE));
        System.out.println("receipt = " + receipt);

    }

    static <T> T tryIt(Supplier<T> action) {
        try {
            return action.get();
        } catch (ParkingLotV2Exception exception) {
            System.out.println("Rejected: " + exception.getMessage());
        }
        return null;
    }
}
