package com.core.gateway.modules.booking_service.dto.room_inventory;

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
