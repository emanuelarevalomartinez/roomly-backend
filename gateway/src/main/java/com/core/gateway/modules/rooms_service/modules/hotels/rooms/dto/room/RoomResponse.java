package com.core.gateway.modules.rooms_service.modules.hotels.rooms.dto.room;

public record RoomResponse(
        String id,
        String hotelId,
        String roomTypeId,
        String roomNumber,
        Integer floor,
        String status,
        String createdAt,
        String updatedAt
) {
}
