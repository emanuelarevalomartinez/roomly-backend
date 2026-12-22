package com.core.booking_service.modules.room_inventory.dto;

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
