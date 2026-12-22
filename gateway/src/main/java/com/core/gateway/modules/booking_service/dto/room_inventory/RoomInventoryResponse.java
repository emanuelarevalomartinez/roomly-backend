package com.core.gateway.modules.booking_service.dto.room_inventory;

public record RoomInventoryResponse(
        String id,
        String hotelId,
        String roomTypeId,
        String inventoryDate,
        Integer totalQuantity,
        Integer reservedQuantity,
        Integer available,
        String createdAt,
        String updatedAt
) {
}
