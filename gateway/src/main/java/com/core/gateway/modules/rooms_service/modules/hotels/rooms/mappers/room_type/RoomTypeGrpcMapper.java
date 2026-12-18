package com.core.gateway.modules.rooms_service.modules.hotels.rooms.mappers.room_type;

import com.core.gateway.modules.rooms_service.modules.hotels.rooms.dto.room_type.CreateRoomTypeRequest;
import com.core.gateway.modules.rooms_service.modules.hotels.rooms.dto.room_type.UpdateRoomTypeRequest;
import com.core.gateway.modules.rooms_service.modules.hotels.rooms.dto.room_type.DeleteRoomTypeResponse;
import com.core.gateway.modules.rooms_service.modules.hotels.rooms.dto.room_type.RoomTypeResponse;

public final class RoomTypeGrpcMapper {

    private RoomTypeGrpcMapper() {
    }

    public static com.core.gateway.grpc.roomtype.CreateRoomTypeRequest toGrpc(
            CreateRoomTypeRequest request
    ) {
        var builder = com.core.gateway.grpc.roomtype.CreateRoomTypeRequest.newBuilder()
                .setHotelId(request.hotelId())
                .setName(request.name())
                .setCapacity(request.capacity())
                .addAllAmenities(request.amenities() != null ? request.amenities() : java.util.List.of())
                .setBasePrice(request.basePrice())
                .setCurrency(request.currency());

        if (request.description() != null) {
            builder.setDescription(request.description());
        }

        if (request.bedConfiguration() != null) {
            builder.setBedConfiguration(request.bedConfiguration());
        }

        if (request.status() != null) {
            builder.setStatus(request.status());
        }

        return builder.build();
    }

    public static com.core.gateway.grpc.roomtype.UpdateRoomTypeRequest toGrpc(
            String id,
            UpdateRoomTypeRequest request
    ) {
        var builder = com.core.gateway.grpc.roomtype.UpdateRoomTypeRequest.newBuilder()
                .setId(id);

        if (request.hotelId() != null) {
            builder.setHotelId(request.hotelId());
        }

        if (request.name() != null) {
            builder.setName(request.name());
        }

        if (request.description() != null) {
            builder.setDescription(request.description());
        }

        if (request.capacity() != null) {
            builder.setCapacity(request.capacity());
        }

        if (request.bedConfiguration() != null) {
            builder.setBedConfiguration(request.bedConfiguration());
        }

        if (request.amenities() != null) {
            builder.addAllAmenities(request.amenities());
        }

        if (request.basePrice() != null) {
            builder.setBasePrice(request.basePrice());
        }

        if (request.currency() != null) {
            builder.setCurrency(request.currency());
        }

        if (request.status() != null) {
            builder.setStatus(request.status());
        }

        return builder.build();
    }

    public static RoomTypeResponse toResponse(
            com.core.gateway.grpc.roomtype.RoomTypeResponse response
    ) {
        return new RoomTypeResponse(
                response.getId(),
                response.getHotelId(),
                response.getName(),
                response.hasDescription() ? response.getDescription() : null,
                response.getCapacity(),
                response.hasBedConfiguration() ? response.getBedConfiguration() : null,
                response.getAmenitiesList(),
                response.getBasePrice(),
                response.getCurrency(),
                response.getStatus(),
                response.getCreatedAt(),
                response.getUpdatedAt()
        );
    }

    public static DeleteRoomTypeResponse toDeleteResponse(
            com.core.gateway.grpc.roomtype.DeleteRoomTypeResponse response
    ) {
        return new DeleteRoomTypeResponse(
                response.getId(),
                response.getMessage()
        );
    }
}
