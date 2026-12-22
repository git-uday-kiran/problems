package problems.parking_lot_v2;

import lombok.Getter;

public enum VehicleType {
    CAR(null),
    BIKE(null);

    @Getter
    private final PriceCalculator priceCalculator;

    VehicleType(PriceCalculator priceCalculator) {
        this.priceCalculator = priceCalculator;
    }
}
