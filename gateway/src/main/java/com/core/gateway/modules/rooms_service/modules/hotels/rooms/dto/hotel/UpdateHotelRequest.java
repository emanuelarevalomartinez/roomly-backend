package com.core.gateway.modules.rooms_service.modules.hotels.rooms.dto.hotel;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;

public record UpdateHotelRequest(


        @Size(max = 120, message = "Hotel name must not exceed 120 characters")
        String name,

        @Size(max = 150, message = "Hotel slug must not exceed 150 characters")
        String slug,

        @Size(max = 2000, message = "Hotel description must not exceed 2000 characters")
        String description,

        @Size(max = 255, message = "Hotel address must not exceed 255 characters")
        String address,

        @Size(max = 100, message = "Hotel city must not exceed 100 characters")
        String city,

        @Size(max = 100, message = "Hotel country must not exceed 100 characters")
        String country,

        @Min(value = 1, message = "Star rating must be at least 1")
        @Max(value = 5, message = "Star rating must not exceed 5")
        Integer starRating,

        String status
) {
}