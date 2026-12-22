package com.core.booking_service.modules.room_inventory.mock;

import java.util.UUID;

public final class MockIds {

    private MockIds() {
    }

    public static String hotelId(String provided) {
        return (provided != null && !provided.isBlank())
                ? provided
                : UUID.randomUUID().toString();
    }

    public static String roomTypeId(String provided) {
        return (provided != null && !provided.isBlank())
                ? provided
                : UUID.randomUUID().toString();
    }
}
