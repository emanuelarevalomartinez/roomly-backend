package com.core.gateway.modules.booking_service.dto.room_inventory;

import jakarta.validation.constraints.*;

public record RoomInventoryIdRequest(

        @NotBlank(message = "id is required")
        @Pattern(
                regexp = "^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$",
                message = "id must be a valid UUID"
        )
        String id
) {
}
