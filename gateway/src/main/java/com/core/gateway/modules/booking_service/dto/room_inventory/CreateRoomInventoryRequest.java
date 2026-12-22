package com.core.gateway.modules.booking_service.dto.room_inventory;

import jakarta.validation.constraints.*;

public record CreateRoomInventoryRequest(

        @NotBlank(message = "hotelId is required")
        @Size(max = 36, message = "hotelId must not exceed 36 characters")
        String hotelId,

        @NotBlank(message = "roomTypeId is required")
        @Size(max = 36, message = "roomTypeId must not exceed 36 characters")
        String roomTypeId,

        @NotBlank(message = "inventoryDate is required")
        @Pattern(
                regexp = "^\\d{4}-\\d{2}-\\d{2}$",
                message = "inventoryDate must be a valid ISO date (YYYY-MM-DD)"
        )
        String inventoryDate,

        @NotNull(message = "totalQuantity is required")
        @Positive(message = "totalQuantity must be > 0")
        Integer totalQuantity,

        @Min(value = 0, message = "reservedQuantity must be >= 0")
        Integer reservedQuantity
) {
}
