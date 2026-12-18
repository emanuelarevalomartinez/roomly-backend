package com.core.gateway.modules.rooms_service.modules.hotels.rooms.services.room_type;

import com.core.gateway.grpc.roomtype.RoomTypeServiceGrpc;
import com.core.gateway.modules.rooms_service.modules.hotels.rooms.dto.room_type.CreateRoomTypeRequest;
import com.core.gateway.modules.rooms_service.modules.hotels.rooms.dto.room_type.DeleteRoomTypeResponse;
import com.core.gateway.modules.rooms_service.modules.hotels.rooms.dto.room_type.RoomTypeResponse;
import com.core.gateway.modules.rooms_service.modules.hotels.rooms.dto.room_type.UpdateRoomTypeRequest;
import com.core.gateway.modules.rooms_service.modules.hotels.rooms.mappers.room_type.RoomTypeGrpcMapper;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import jakarta.annotation.PreDestroy;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Log4j2
public class RoomTypeGrpcClientImpl implements RoomTypeGrpcClient {

    private final ManagedChannel channel;
    private final RoomTypeServiceGrpc.RoomTypeServiceBlockingStub stub;

    public RoomTypeGrpcClientImpl(
            @Value("${rooms.grpc.host}") String host,
            @Value("${rooms.grpc.port}") int port
    ) {
        this.channel = ManagedChannelBuilder
                .forAddress(host, port)
                .usePlaintext()
                .build();

        this.stub = RoomTypeServiceGrpc.newBlockingStub(channel);
    }

    @Override
    public RoomTypeResponse createRoomType(CreateRoomTypeRequest request) {

        log.info("Sending room type creation request to Rooms service");

        var grpcRequest = RoomTypeGrpcMapper.toGrpc(request);

        var grpcResponse = stub.createRoomType(grpcRequest);

        log.info("Room type created successfully. ID: {}", grpcResponse.getId());

        return RoomTypeGrpcMapper.toResponse(grpcResponse);
    }

    @Override
    public List<RoomTypeResponse> findAllRoomTypes() {

        log.info("Requesting all room types from Rooms service");

        var grpcRequest =
                com.core.gateway.grpc.roomtype.FindAllRoomTypesRequest
                        .getDefaultInstance();

        var grpcResponse = stub.findAllRoomTypes(grpcRequest);

        return grpcResponse.getRoomTypesList()
                .stream()
                .map(RoomTypeGrpcMapper::toResponse)
                .toList();
    }

    @Override
    public RoomTypeResponse findRoomTypeById(String id) {

        log.info("Requesting room type with ID: {}", id);

        var grpcRequest =
                com.core.gateway.grpc.roomtype.FindRoomTypeByIdRequest
                        .newBuilder()
                        .setId(id)
                        .build();

        var grpcResponse = stub.findRoomTypeById(grpcRequest);

        return RoomTypeGrpcMapper.toResponse(grpcResponse);
    }

    @Override
    public List<RoomTypeResponse> findRoomTypesByHotel(String hotelId) {

        log.info("Requesting room types for hotel ID: {}", hotelId);

        var grpcRequest =
                com.core.gateway.grpc.roomtype.FindRoomTypesByHotelRequest
                        .newBuilder()
                        .setHotelId(hotelId)
                        .build();

        var grpcResponse = stub.findRoomTypesByHotel(grpcRequest);

        return grpcResponse.getRoomTypesList()
                .stream()
                .map(RoomTypeGrpcMapper::toResponse)
                .toList();
    }

    @Override
    public RoomTypeResponse updateRoomType(
            String id,
            UpdateRoomTypeRequest request
    ) {

        log.info("Sending update request for room type ID: {}", id);

        var grpcRequest = RoomTypeGrpcMapper.toGrpc(id, request);

        var grpcResponse = stub.updateRoomType(grpcRequest);

        log.info("Room type updated successfully. ID: {}", grpcResponse.getId());

        return RoomTypeGrpcMapper.toResponse(grpcResponse);
    }

    @Override
    public DeleteRoomTypeResponse deleteRoomType(String id) {

        log.info("Sending deletion request for room type ID: {}", id);

        var grpcRequest =
                com.core.gateway.grpc.roomtype.DeleteRoomTypeRequest
                        .newBuilder()
                        .setId(id)
                        .build();

        var grpcResponse = stub.deleteRoomType(grpcRequest);

        log.info("Room type deleted successfully. ID: {}", grpcResponse.getId());

        return RoomTypeGrpcMapper.toDeleteResponse(grpcResponse);
    }

    @PreDestroy
    public void shutdown() {
        channel.shutdown();
    }

}
