package com.core.gateway.modules.rooms_service.modules.hotels.rooms.dto.room_type;

import jakarta.validation.constraints.*;

public record RoomTypeIdRequest(

        @NotBlank(message = "id is required")
        @Pattern(
                regexp = "^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$",
                message = "id must be a valid UUID"
        )
        String id
) {
}
