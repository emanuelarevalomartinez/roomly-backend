package com.core.gateway.modules.rooms_service.modules.hotels.rooms.dto.room;

import jakarta.validation.constraints.*;

public record CreateRoomRequest(

        @NotBlank(message = "hotelId is required")
        @Pattern(
                regexp = "^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$",
                message = "hotelId must be a valid UUID"
        )
        String hotelId,

        @NotBlank(message = "roomTypeId is required")
        @Pattern(
                regexp = "^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$",
                message = "roomTypeId must be a valid UUID"
        )
        String roomTypeId,

        @NotBlank(message = "roomNumber is required")
        @Size(max = 20, message = "roomNumber must not exceed 20 characters")
        String roomNumber,

        @Min(value = 0, message = "floor must be >= 0")
        Integer floor,

        @Pattern(
                regexp = "ACTIVE|MAINTENANCE|INACTIVE",
                message = "status must be ACTIVE, MAINTENANCE or INACTIVE"
        )
        String status
) {
}
