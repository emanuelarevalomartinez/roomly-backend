package com.core.gateway.modules.rooms_service.modules.hotels.rooms.mappers.room;

import com.core.gateway.modules.rooms_service.modules.hotels.rooms.dto.room.CreateRoomRequest;
import com.core.gateway.modules.rooms_service.modules.hotels.rooms.dto.room.UpdateRoomRequest;
import com.core.gateway.modules.rooms_service.modules.hotels.rooms.dto.room.DeleteRoomResponse;
import com.core.gateway.modules.rooms_service.modules.hotels.rooms.dto.room.RoomResponse;

public final class RoomGrpcMapper {

    private RoomGrpcMapper() {
    }

    public static com.core.gateway.grpc.room.CreateRoomRequest toGrpc(
            CreateRoomRequest request
    ) {
        var builder = com.core.gateway.grpc.room.CreateRoomRequest.newBuilder()
                .setHotelId(request.hotelId())
                .setRoomTypeId(request.roomTypeId())
                .setRoomNumber(request.roomNumber());

        if (request.floor() != null) {
            builder.setFloor(request.floor());
        }

        if (request.status() != null) {
            builder.setStatus(request.status());
        }

        return builder.build();
    }

    public static com.core.gateway.grpc.room.UpdateRoomRequest toGrpc(
            String id,
            UpdateRoomRequest request
    ) {
        var builder = com.core.gateway.grpc.room.UpdateRoomRequest.newBuilder()
                .setId(id);

        if (request.hotelId() != null) {
            builder.setHotelId(request.hotelId());
        }

        if (request.roomTypeId() != null) {
            builder.setRoomTypeId(request.roomTypeId());
        }

        if (request.roomNumber() != null) {
            builder.setRoomNumber(request.roomNumber());
        }

        if (request.floor() != null) {
            builder.setFloor(request.floor());
        }

        if (request.status() != null) {
            builder.setStatus(request.status());
        }

        return builder.build();
    }

    public static RoomResponse toResponse(
            com.core.gateway.grpc.room.RoomResponse response
    ) {
        return new RoomResponse(
                response.getId(),
                response.getHotelId(),
                response.getRoomTypeId(),
                response.getRoomNumber(),
                response.hasFloor() ? response.getFloor() : null,
                response.getStatus(),
                response.getCreatedAt(),
                response.getUpdatedAt()
        );
    }

    public static DeleteRoomResponse toDeleteResponse(
            com.core.gateway.grpc.room.DeleteRoomResponse response
    ) {
        return new DeleteRoomResponse(
                response.getId(),
                response.getMessage()
        );
    }
}
