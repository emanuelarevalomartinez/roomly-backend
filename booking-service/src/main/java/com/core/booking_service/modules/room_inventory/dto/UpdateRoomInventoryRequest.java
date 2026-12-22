package com.core.booking_service.modules.room_inventory.dto;

import jakarta.validation.constraints.*;

public record UpdateRoomInventoryRequest(

        @Size(max = 36, message = "hotelId must not exceed 36 characters")
        String hotelId,

        @Size(max = 36, message = "roomTypeId must not exceed 36 characters")
        String roomTypeId,

        @Pattern(
                regexp = "^\\d{4}-\\d{2}-\\d{2}$",
                message = "inventoryDate must be a valid ISO date (YYYY-MM-DD)"
        )
        String inventoryDate,

        @Positive(message = "totalQuantity must be > 0")
        Integer totalQuantity,

        @Min(value = 0, message = "reservedQuantity must be >= 0")
        Integer reservedQuantity
) {
}
