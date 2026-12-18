package com.core.gateway.modules.rooms_service.modules.hotels.rooms.dto.room_type;

import jakarta.validation.constraints.*;

import java.util.List;

public record CreateRoomTypeRequest(

        @NotBlank(message = "hotelId is required")
        @Pattern(
                regexp = "^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$",
                message = "hotelId must be a valid UUID"
        )
        String hotelId,

        @NotBlank(message = "name is required")
        @Size(min = 1, max = 100, message = "name must not exceed 100 characters")
        String name,

        @Size(max = 1000, message = "description must not exceed 1000 characters")
        String description,

        @NotNull(message = "capacity is required")
        @Min(value = 1, message = "capacity must be >= 1")
        @Max(value = 20, message = "capacity must be <= 20")
        Integer capacity,

        @Size(max = 100, message = "bedConfiguration must not exceed 100 characters")
        String bedConfiguration,

        @Size(max = 30, message = "amenities must contain at most 30 elements")
        List<@NotNull String> amenities,

        @NotBlank(message = "basePrice is required")
        @Pattern(
                regexp = "^\\d+(\\.\\d{1,2})?$",
                message = "basePrice must be a positive decimal with up to 2 decimals"
        )
        String basePrice,

        @NotBlank(message = "currency is required")
        @Size(min = 3, max = 3, message = "currency must be exactly 3 characters (ISO 4217)")
        @Pattern(
                regexp = "^[A-Z]{3}$",
                message = "currency must be a valid ISO 4217 code (e.g. USD, EUR, CRC)"
        )
        String currency,

        @Pattern(
                regexp = "ACTIVE|INACTIVE",
                message = "status must be ACTIVE or INACTIVE"
        )
        String status
) {
}
