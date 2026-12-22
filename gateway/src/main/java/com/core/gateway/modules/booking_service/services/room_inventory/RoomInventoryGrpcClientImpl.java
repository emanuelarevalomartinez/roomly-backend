package com.core.gateway.modules.booking_service.services.room_inventory;

import com.core.gateway.grpc.roominventory.RoomInventoryServiceGrpc;
import com.core.gateway.modules.booking_service.dto.room_inventory.*;
import com.core.gateway.modules.booking_service.mappers.room_inventory.RoomInventoryGrpcMapper;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import jakarta.annotation.PreDestroy;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Log4j2
public class RoomInventoryGrpcClientImpl implements RoomInventoryGrpcClient {

    private final ManagedChannel channel;
    private final RoomInventoryServiceGrpc.RoomInventoryServiceBlockingStub stub;

    public RoomInventoryGrpcClientImpl(
            @Value("${booking.grpc.host}") String host,
            @Value("${booking.grpc.port}") int port
    ) {
        this.channel = ManagedChannelBuilder
                .forAddress(host, port)
                .usePlaintext()
                .build();

        this.stub = RoomInventoryServiceGrpc.newBlockingStub(channel);
    }

    @Override
    public RoomInventoryResponse createRoomInventory(CreateRoomInventoryRequest request) {

        log.info("Sending room inventory creation request to Booking service");

        var grpcRequest = RoomInventoryGrpcMapper.toGrpc(request);

        var grpcResponse = stub.createRoomInventory(grpcRequest);

        log.info("Room inventory created successfully. ID: {}", grpcResponse.getId());

        return RoomInventoryGrpcMapper.toResponse(grpcResponse);
    }

    @Override
    public List<RoomInventoryResponse> findAllRoomInventories(String hotelId, String roomTypeId) {

        log.info("Requesting all room inventories from Booking service");

        var builder = com.core.gateway.grpc.roominventory.FindAllRoomInventoriesRequest.newBuilder();

        if (hotelId != null) {
            builder.setHotelId(hotelId);
        }

        if (roomTypeId != null) {
            builder.setRoomTypeId(roomTypeId);
        }

        var grpcResponse = stub.findAllRoomInventories(builder.build());

        return grpcResponse.getRoomInventoriesList()
                .stream()
                .map(RoomInventoryGrpcMapper::toResponse)
                .toList();
    }

    @Override
    public RoomInventoryResponse findRoomInventoryById(String id) {

        log.info("Requesting room inventory with ID: {}", id);

        var grpcRequest =
                com.core.gateway.grpc.roominventory.FindRoomInventoryByIdRequest
                        .newBuilder()
                        .setId(id)
                        .build();

        var grpcResponse = stub.findRoomInventoryById(grpcRequest);

        return RoomInventoryGrpcMapper.toResponse(grpcResponse);
    }

    @Override
    public RoomInventoryResponse updateRoomInventory(
            String id,
            UpdateRoomInventoryRequest request
    ) {

        log.info("Sending update request for room inventory ID: {}", id);

        var grpcRequest = RoomInventoryGrpcMapper.toGrpc(id, request);

        var grpcResponse = stub.updateRoomInventory(grpcRequest);

        log.info("Room inventory updated successfully. ID: {}", grpcResponse.getId());

        return RoomInventoryGrpcMapper.toResponse(grpcResponse);
    }

    @Override
    public DeleteRoomInventoryResponse deleteRoomInventory(String id) {

        log.info("Sending deletion request for room inventory ID: {}", id);

        var grpcRequest =
                com.core.gateway.grpc.roominventory.DeleteRoomInventoryRequest
                        .newBuilder()
                        .setId(id)
                        .build();

        var grpcResponse = stub.deleteRoomInventory(grpcRequest);

        log.info("Room inventory deleted successfully. ID: {}", grpcResponse.getId());

        return RoomInventoryGrpcMapper.toDeleteResponse(grpcResponse);
    }

    @PreDestroy
    public void shutdown() {
        channel.shutdown();
    }
}
