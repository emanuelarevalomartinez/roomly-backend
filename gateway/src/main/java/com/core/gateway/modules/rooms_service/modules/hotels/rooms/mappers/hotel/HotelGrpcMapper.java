package com.core.gateway.modules.rooms_service.modules.hotels.rooms.mappers.hotel;

import com.core.gateway.modules.rooms_service.modules.hotels.rooms.dto.hotel.CreateHotelRequest;
import com.core.gateway.modules.rooms_service.modules.hotels.rooms.dto.hotel.DeleteHotelResponse;
import com.core.gateway.modules.rooms_service.modules.hotels.rooms.dto.hotel.HotelResponse;
import com.core.gateway.modules.rooms_service.modules.hotels.rooms.dto.hotel.UpdateHotelRequest;

public final class HotelGrpcMapper {

    private HotelGrpcMapper() {
    }

    public static com.core.gateway.grpc.hotel.CreateHotelRequest toGrpc(
            CreateHotelRequest request
    ) {
        var builder = com.core.gateway.grpc.hotel.CreateHotelRequest.newBuilder()
                .setName(request.name())
                .setSlug(request.slug())
                .setAddress(request.address())
                .setCity(request.city())
                .setCountry(request.country())
                .setStarRating(request.starRating());

        if (request.description() != null) {
            builder.setDescription(request.description());
        }

        if (request.status() != null) {
            builder.setStatus(request.status());
        }

        return builder.build();
    }

    public static com.core.gateway.grpc.hotel.UpdateHotelRequest toGrpc(
            String id,
            UpdateHotelRequest request
    ) {
        var builder = com.core.gateway.grpc.hotel.UpdateHotelRequest.newBuilder()
                .setId(id);

        if (request.name() != null) {
            builder.setName(request.name());
        }

        if (request.slug() != null) {
            builder.setSlug(request.slug());
        }

        if (request.description() != null) {
            builder.setDescription(request.description());
        }

        if (request.address() != null) {
            builder.setAddress(request.address());
        }

        if (request.city() != null) {
            builder.setCity(request.city());
        }

        if (request.country() != null) {
            builder.setCountry(request.country());
        }

        if (request.starRating() != null) {
            builder.setStarRating(request.starRating());
        }

        if (request.status() != null) {
            builder.setStatus(request.status());
        }

        return builder.build();
    }

    public static HotelResponse toResponse(
            com.core.gateway.grpc.hotel.HotelResponse response
    ) {
        return new HotelResponse(
                response.getId(),
                response.getName(),
                response.getSlug(),
                response.hasDescription() ? response.getDescription() : null,
                response.getAddress(),
                response.getCity(),
                response.getCountry(),
                response.getStarRating(),
                response.getStatus(),
                response.getCreatedAt(),
                response.getUpdatedAt()
        );
    }

    public static DeleteHotelResponse toDeleteResponse(
            com.core.gateway.grpc.hotel.DeleteHotelResponse response
    ) {
        return new DeleteHotelResponse(
                response.getId(),
                response.getMessage()
        );
    }
}