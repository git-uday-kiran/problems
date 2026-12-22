package problems.parking_lot_v2;

import java.time.Duration;

public interface PriceCalculator {
    long calculate(VehicleType vehicleType, Duration duration);
}
