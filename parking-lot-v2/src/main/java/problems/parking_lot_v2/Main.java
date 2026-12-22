package problems.parking_lot_v2;

import java.time.Clock;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.function.Supplier;

public class Main {
    public static void main(String[] args) {
        System.out.println(" ---- Parking Lot V2 ---- ");

        Clock clock = Clock.systemUTC();
        SlotManager slotManager = new SlotManager();
        slotManager.registerNewSlot(1, VehicleType.BIKE);

        HourlyPriceCalculator priceCalculator = new HourlyPriceCalculator(Map.of(
                VehicleType.BIKE, 100L,
                VehicleType.CAR, 200L
        ));

        ParkingLot parkingLot = new ParkingLot(clock, slotManager, priceCalculator);
        tryIt(() -> {
            Receipt receipt = parkingLot.park(VehicleType.BIKE);
            System.out.println("receipt = " + receipt);
            long chargedPrice = parkingLot.unpark(receipt.id());
            System.out.println("Charged Price: " + chargedPrice);
        });

    }

    static void sleep(int seconds) {
        try {
            TimeUnit.SECONDS.sleep(seconds);
        } catch (InterruptedException ignored) {
        }
    }

    static void tryIt(Runnable action) {
        try {
            action.run();
        } catch (ParkingLotV2Exception exception) {
            System.out.println("Rejected: " + exception.getMessage());
        }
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
