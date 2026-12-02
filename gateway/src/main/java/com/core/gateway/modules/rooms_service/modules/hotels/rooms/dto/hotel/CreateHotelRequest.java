package com.core.gateway.modules.rooms_service.modules.hotels.rooms.dto.hotel;

import jakarta.validation.constraints.*;

public record CreateHotelRequest(

        @NotBlank(message = "Hotel name is required")
        @Size(max = 120, message = "Hotel name must not exceed 120 characters")
        String name,

        @NotBlank(message = "Hotel slug is required")
        @Size(max = 150, message = "Hotel slug must not exceed 150 characters")
        String slug,

        @Size(max = 2000, message = "Hotel description must not exceed 2000 characters")
        String description,

        @NotBlank(message = "Hotel address is required")
        @Size(max = 255, message = "Hotel address must not exceed 255 characters")
        String address,

        @NotBlank(message = "Hotel city is required")
        @Size(max = 100, message = "Hotel city must not exceed 100 characters")
        String city,

        @NotBlank(message = "Hotel country is required")
        @Size(max = 100, message = "Hotel country must not exceed 100 characters")
        String country,

        @NotNull(message = "Star rating is required")
        @Min(value = 1, message = "Star rating must be at least 1")
        @Max(value = 5, message = "Star rating must not exceed 5")
        Integer starRating,

        @Pattern(
                regexp = "ACTIVE|INACTIVE",
                message = "Hotel status must be ACTIVE or INACTIVE"
        )
        String status
) {
}