package problems.parking_lot_v2;

import java.time.Duration;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

public final class HourlyPriceCalculator implements PriceCalculator {

    private final Map<VehicleType, Long> hourlyPrices;

    public HourlyPriceCalculator(Map<VehicleType, Long> hourlyPrices) {
        this.hourlyPrices = hourlyPrices;
        for (VehicleType vehicleType : VehicleType.values()) {
            Objects.requireNonNull(hourlyPrices.get(vehicleType), "Hourly prices is not configured for: " + vehicleType);
        }
    }

    @Override
    public long calculate(VehicleType vehicleType, Duration duration) {
        Long hourlyPrice = hourlyPrices.get(vehicleType);

        long hours = duration.toHours();
        long remainingMinutes = duration.toMillis() % TimeUnit.HOURS.convert(1, TimeUnit.MILLISECONDS);
        long priceHours = (hours == 0 && remainingMinutes == 0) ? 1 : hours + (remainingMinutes == 0 ? 0 : 1);

        return priceHours * hourlyPrice;
    }
}
