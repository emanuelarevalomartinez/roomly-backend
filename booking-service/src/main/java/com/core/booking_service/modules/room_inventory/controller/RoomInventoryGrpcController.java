package com.core.booking_service.modules.room_inventory.controller;

import com.core.booking_service.grpc.roominventory.RoomInventoryServiceGrpc;
import com.core.booking_service.modules.room_inventory.dto.CreateRoomInventoryRequest;
import com.core.booking_service.modules.room_inventory.dto.DeleteRoomInventoryResponse;
import com.core.booking_service.modules.room_inventory.dto.RoomInventoryResponse;
import com.core.booking_service.modules.room_inventory.dto.UpdateRoomInventoryRequest;
import com.core.booking_service.modules.room_inventory.service.RoomInventoryService;
import io.grpc.stub.StreamObserver;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.grpc.server.service.GrpcService;

@GrpcService
@RequiredArgsConstructor
@Slf4j
public class RoomInventoryGrpcController
        extends RoomInventoryServiceGrpc.RoomInventoryServiceImplBase {

    private final RoomInventoryService service;

    @Override
    public void createRoomInventory(
            com.core.booking_service.grpc.roominventory.CreateRoomInventoryRequest request,
            StreamObserver<com.core.booking_service.grpc.roominventory.RoomInventoryResponse> responseObserver
    ) {
        log.info("CreateRoomInventory request: {}", request);

        CreateRoomInventoryRequest dto = new CreateRoomInventoryRequest(
                request.getHotelId(),
                request.getRoomTypeId(),
                request.getInventoryDate(),
                request.getTotalQuantity(),
                request.hasReservedQuantity() ? request.getReservedQuantity() : null
        );

        responseObserver.onNext(toProto(service.create(dto)));
        responseObserver.onCompleted();
    }

    @Override
    public void findAllRoomInventories(
            com.core.booking_service.grpc.roominventory.FindAllRoomInventoriesRequest request,
            StreamObserver<com.core.booking_service.grpc.roominventory.FindAllRoomInventoriesResponse> responseObserver
    ) {
        var inventories = service.findAll();

        if (request.hasHotelId()) {
            inventories = service.findByHotelId(request.getHotelId());
        } else if (request.hasRoomTypeId()) {
            inventories = service.findByRoomTypeId(request.getRoomTypeId());
        }

        responseObserver.onNext(
                com.core.booking_service.grpc.roominventory.FindAllRoomInventoriesResponse.newBuilder()
                        .addAllRoomInventories(inventories.stream().map(this::toProto).toList())
                        .build()
        );
        responseObserver.onCompleted();
    }

    @Override
    public void findRoomInventoryById(
            com.core.booking_service.grpc.roominventory.FindRoomInventoryByIdRequest request,
            StreamObserver<com.core.booking_service.grpc.roominventory.RoomInventoryResponse> responseObserver
    ) {
        responseObserver.onNext(toProto(service.findById(request.getId())));
        responseObserver.onCompleted();
    }

    @Override
    public void updateRoomInventory(
            com.core.booking_service.grpc.roominventory.UpdateRoomInventoryRequest request,
            StreamObserver<com.core.booking_service.grpc.roominventory.RoomInventoryResponse> responseObserver
    ) {
        log.info("UpdateRoomInventory request: {}", request);

        UpdateRoomInventoryRequest dto = new UpdateRoomInventoryRequest(
                request.hasHotelId() ? request.getHotelId() : null,
                request.hasRoomTypeId() ? request.getRoomTypeId() : null,
                request.hasInventoryDate() ? request.getInventoryDate() : null,
                request.hasTotalQuantity() ? request.getTotalQuantity() : null,
                request.hasReservedQuantity() ? request.getReservedQuantity() : null
        );

        responseObserver.onNext(toProto(service.update(request.getId(), dto)));
        responseObserver.onCompleted();
    }

    @Override
    public void deleteRoomInventory(
            com.core.booking_service.grpc.roominventory.DeleteRoomInventoryRequest request,
            StreamObserver<com.core.booking_service.grpc.roominventory.DeleteRoomInventoryResponse> responseObserver
    ) {
        DeleteRoomInventoryResponse deleted = service.delete(request.getId());

        responseObserver.onNext(
                com.core.booking_service.grpc.roominventory.DeleteRoomInventoryResponse.newBuilder()
                        .setId(deleted.id())
                        .setMessage(deleted.message())
                        .build()
        );
        responseObserver.onCompleted();
    }

    private com.core.booking_service.grpc.roominventory.RoomInventoryResponse toProto(
            RoomInventoryResponse dto
    ) {
        return com.core.booking_service.grpc.roominventory.RoomInventoryResponse.newBuilder()
                .setId(dto.id())
                .setHotelId(dto.hotelId())
                .setRoomTypeId(dto.roomTypeId())
                .setInventoryDate(dto.inventoryDate())
                .setTotalQuantity(dto.totalQuantity())
                .setReservedQuantity(dto.reservedQuantity())
                .setAvailable(dto.available())
                .setCreatedAt(dto.createdAt() != null ? dto.createdAt() : "")
                .setUpdatedAt(dto.updatedAt() != null ? dto.updatedAt() : "")
                .build();
    }
}
