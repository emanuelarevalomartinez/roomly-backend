package com.core.gateway.modules.rooms_service.modules.hotels.rooms.dto.room_type;

import java.util.List;

public record RoomTypeResponse(
        String id,
        String hotelId,
        String name,
        String description,
        Integer capacity,
        String bedConfiguration,
        List<String> amenities,
        String basePrice,
        String currency,
        String status,
        String createdAt,
        String updatedAt
) {
}
