package com.core.gateway.modules.rooms_service.modules.hotels.rooms.services.room;

import com.core.gateway.grpc.room.RoomServiceGrpc;
import com.core.gateway.modules.rooms_service.modules.hotels.rooms.dto.room.CreateRoomRequest;
import com.core.gateway.modules.rooms_service.modules.hotels.rooms.dto.room.DeleteRoomResponse;
import com.core.gateway.modules.rooms_service.modules.hotels.rooms.dto.room.RoomResponse;
import com.core.gateway.modules.rooms_service.modules.hotels.rooms.dto.room.UpdateRoomRequest;

import com.core.gateway.modules.rooms_service.modules.hotels.rooms.mappers.room.RoomGrpcMapper;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;

import jakarta.annotation.PreDestroy;

import lombok.extern.log4j.Log4j2;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Log4j2
public class RoomGrpcClientImpl implements RoomGrpcClient {

    private final ManagedChannel channel;
    private final RoomServiceGrpc.RoomServiceBlockingStub stub;

    public RoomGrpcClientImpl(
            @Value("${rooms.grpc.host}") String host,
            @Value("${rooms.grpc.port}") int port
    ) {
        this.channel = ManagedChannelBuilder
                .forAddress(host, port)
                .usePlaintext()
                .build();

        this.stub = RoomServiceGrpc.newBlockingStub(channel);
    }

    @Override
    public RoomResponse createRoom(CreateRoomRequest request) {

        log.info("Sending room creation request to Rooms service");

        var grpcRequest = RoomGrpcMapper.toGrpc(request);

        var grpcResponse = stub.createRoom(grpcRequest);

        log.info("Room created successfully. ID: {}", grpcResponse.getId());

        return RoomGrpcMapper.toResponse(grpcResponse);
    }

    @Override
    public List<RoomResponse> findAllRooms() {

        log.info("Requesting all rooms from Rooms service");

        var grpcRequest =
                com.core.gateway.grpc.room.FindAllRoomsRequest
                        .getDefaultInstance();

        var grpcResponse = stub.findAllRooms(grpcRequest);

        return grpcResponse.getRoomsList()
                .stream()
                .map(RoomGrpcMapper::toResponse)
                .toList();
    }

    @Override
    public RoomResponse findRoomById(String id) {

        log.info("Requesting room with ID: {}", id);

        var grpcRequest =
                com.core.gateway.grpc.room.FindRoomByIdRequest
                        .newBuilder()
                        .setId(id)
                        .build();

        var grpcResponse = stub.findRoomById(grpcRequest);

        return RoomGrpcMapper.toResponse(grpcResponse);
    }

    @Override
    public List<RoomResponse> findRoomsByHotel(String hotelId) {

        log.info("Requesting rooms for hotel ID: {}", hotelId);

        var grpcRequest =
                com.core.gateway.grpc.room.FindRoomsByHotelRequest
                        .newBuilder()
                        .setHotelId(hotelId)
                        .build();

        var grpcResponse = stub.findRoomsByHotel(grpcRequest);

        return grpcResponse.getRoomsList()
                .stream()
                .map(RoomGrpcMapper::toResponse)
                .toList();
    }

    @Override
    public List<RoomResponse> findRoomsByRoomType(String roomTypeId) {

        log.info("Requesting rooms for room type ID: {}", roomTypeId);

        var grpcRequest =
                com.core.gateway.grpc.room.FindRoomsByRoomTypeRequest
                        .newBuilder()
                        .setRoomTypeId(roomTypeId)
                        .build();

        var grpcResponse = stub.findRoomsByRoomType(grpcRequest);

        return grpcResponse.getRoomsList()
                .stream()
                .map(RoomGrpcMapper::toResponse)
                .toList();
    }

    @Override
    public RoomResponse updateRoom(
            String id,
            UpdateRoomRequest request
    ) {

        log.info("Sending update request for room ID: {}", id);

        var grpcRequest = RoomGrpcMapper.toGrpc(id, request);

        var grpcResponse = stub.updateRoom(grpcRequest);

        log.info("Room updated successfully. ID: {}", grpcResponse.getId());

        return RoomGrpcMapper.toResponse(grpcResponse);
    }

    @Override
    public DeleteRoomResponse deleteRoom(String id) {

        log.info("Sending deletion request for room ID: {}", id);

        var grpcRequest =
                com.core.gateway.grpc.room.DeleteRoomRequest
                        .newBuilder()
                        .setId(id)
                        .build();

        var grpcResponse = stub.deleteRoom(grpcRequest);

        log.info("Room deleted successfully. ID: {}", grpcResponse.getId());

        return RoomGrpcMapper.toDeleteResponse(grpcResponse);
    }

    @PreDestroy
    public void shutdown() {
        channel.shutdown();
    }
}
