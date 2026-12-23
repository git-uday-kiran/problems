package problems.parking_lot_v2;

import java.time.Clock;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.function.Supplier;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        System.out.println(" ---- Parking Lot V2 ---- ");

//        syncTest();
        concurrencyTest();
    }

    private static void syncTest() {
        Clock clock = Clock.systemUTC();
        SlotManager slotManager = new SlotManager();
        slotManager.registerNewSlot(1, VehicleType.BIKE);
        slotManager.registerNewSlot(1, VehicleType.BIKE);
        slotManager.registerNewSlot(2, VehicleType.CAR);

        HourlyPriceCalculator priceCalculator = new HourlyPriceCalculator(Map.of(
                VehicleType.BIKE, 100L,
                VehicleType.CAR, 200L
        ));

        ParkingLot lot = new ParkingLot(clock, slotManager, priceCalculator);
        tryIt(() -> {
            Receipt bike1 = lot.park(VehicleType.BIKE);
            bike1.print();

            Receipt bike2 = lot.park(VehicleType.BIKE);
            bike2.print();

            tryIt(() -> lot.park(VehicleType.BIKE));
            long bik2Charge = lot.unpark(bike2.id());
            System.out.println("bik2Charge = " + bik2Charge);

            Receipt bike3 = lot.park(VehicleType.BIKE);
            bike3.print();

            int bikeFreeSlots = lot.noOfAvailableSlots(VehicleType.BIKE);
            System.out.println("bikeFreeSlots (Expect 0) = " + bikeFreeSlots);
            long bik1Charge = lot.unpark(bike1.id());
            System.out.println("bik1Charge = " + bik1Charge);
            long bik3Charge = lot.unpark(bike3.id());
            System.out.println("bik3Charge = " + bik3Charge);
            bikeFreeSlots = lot.noOfAvailableSlots(VehicleType.BIKE);
            System.out.println("bikeFreeSlots (Excpect 2) = " + bikeFreeSlots);

            int carFreeSlots = lot.noOfAvailableSlots(VehicleType.CAR);
            System.out.println("carFreeSlots (Expect 1) = " + carFreeSlots);
            Receipt car = lot.park(VehicleType.CAR);
            car.print();
            carFreeSlots = lot.noOfAvailableSlots(VehicleType.CAR);
            System.out.println("carFreeSlots (Expect 0) = " + carFreeSlots);
            long carCharge = lot.unpark(car.id());
            carFreeSlots = lot.noOfAvailableSlots(VehicleType.CAR);
            System.out.println("carFreeSlots (Expect 1) = " + carFreeSlots);

        });
    }

    static void concurrencyTest() throws InterruptedException {
        int count = 1000;

        Clock clock = Clock.systemUTC();
        SlotManager slotManager = new SlotManager();
        for (int i = 0; i < count; i++) {
            slotManager.registerNewSlot(1, VehicleType.BIKE);
        }

        HourlyPriceCalculator priceCalculator = new HourlyPriceCalculator(Map.of(
                VehicleType.BIKE, 100L,
                VehicleType.CAR, 200L
        ));

        ParkingLot lot = new ParkingLot(clock, slotManager, priceCalculator);

        CountDownLatch latch = new CountDownLatch(count);
        CountDownLatch completionLatch = new CountDownLatch(count);

        for (int i = 0; i < count; i++) {
            Thread.ofPlatform().start(() -> {
                latch.countDown();
                try {
                    latch.await();
                    Receipt receipt = lot.park(VehicleType.BIKE);
                    lot.unpark(receipt.id());
                    completionLatch.countDown();
                } catch (InterruptedException ignored) {
                }
            });
        }

        System.out.println("Submitted tasks");
        completionLatch.await();
        int noOfAvailableSlots = lot.noOfAvailableSlots(VehicleType.BIKE);
        System.out.println("noOfAvailableSlots (Expect " + count + ") = " + noOfAvailableSlots);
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
