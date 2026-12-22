package problems.parking_lot_v2;

import java.util.UUID;

public final class ReceiptIdGenerator {
    public String generate() {
        return UUID.randomUUID().toString();
    }
}
