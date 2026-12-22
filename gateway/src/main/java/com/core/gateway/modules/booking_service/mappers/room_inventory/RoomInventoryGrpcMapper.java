package com.core.gateway.modules.booking_service.mappers.room_inventory;


import com.core.gateway.modules.booking_service.dto.room_inventory.*;

public final class RoomInventoryGrpcMapper {

    private RoomInventoryGrpcMapper() {
    }

    public static com.core.gateway.grpc.roominventory.CreateRoomInventoryRequest toGrpc(
            CreateRoomInventoryRequest request
    ) {
        var builder = com.core.gateway.grpc.roominventory.CreateRoomInventoryRequest.newBuilder()
                .setHotelId(request.hotelId())
                .setRoomTypeId(request.roomTypeId())
                .setInventoryDate(request.inventoryDate())
                .setTotalQuantity(request.totalQuantity());

        if (request.reservedQuantity() != null) {
            builder.setReservedQuantity(request.reservedQuantity());
        }

        return builder.build();
    }

    public static com.core.gateway.grpc.roominventory.UpdateRoomInventoryRequest toGrpc(
            String id,
            UpdateRoomInventoryRequest request
    ) {
        var builder = com.core.gateway.grpc.roominventory.UpdateRoomInventoryRequest.newBuilder()
                .setId(id);

        if (request.hotelId() != null) {
            builder.setHotelId(request.hotelId());
        }

        if (request.roomTypeId() != null) {
            builder.setRoomTypeId(request.roomTypeId());
        }

        if (request.inventoryDate() != null) {
            builder.setInventoryDate(request.inventoryDate());
        }

        if (request.totalQuantity() != null) {
            builder.setTotalQuantity(request.totalQuantity());
        }

        if (request.reservedQuantity() != null) {
            builder.setReservedQuantity(request.reservedQuantity());
        }

        return builder.build();
    }

    public static RoomInventoryResponse toResponse(
            com.core.gateway.grpc.roominventory.RoomInventoryResponse response
    ) {
        return new RoomInventoryResponse(
                response.getId(),
                response.getHotelId(),
                response.getRoomTypeId(),
                response.getInventoryDate(),
                response.getTotalQuantity(),
                response.getReservedQuantity(),
                response.getAvailable(),
                response.getCreatedAt(),
                response.getUpdatedAt()
        );
    }

    public static DeleteRoomInventoryResponse toDeleteResponse(
            com.core.gateway.grpc.roominventory.DeleteRoomInventoryResponse response
    ) {
        return new DeleteRoomInventoryResponse(
                response.getId(),
                response.getMessage()
        );
    }
}
