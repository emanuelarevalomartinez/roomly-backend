package com.core.gateway.modules.rooms_service.dto.hotel;

public record HotelResponse(
        String id,
        String name,
        String slug,
        String description,
        String address,
        String city,
        String country,
        int starRating,
        String status,
        String createdAt,
        String updatedAt
) {
}