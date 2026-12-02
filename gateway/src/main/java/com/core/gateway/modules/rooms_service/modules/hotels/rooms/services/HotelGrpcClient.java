package com.core.gateway.modules.rooms_service.modules.hotels.rooms.services;

import com.core.gateway.grpc.hotel.HotelServiceGrpc;
import com.core.gateway.modules.rooms_service.modules.hotels.rooms.dto.hotel.CreateHotelRequest;
import com.core.gateway.modules.rooms_service.modules.hotels.rooms.dto.hotel.UpdateHotelRequest;
import com.core.gateway.modules.rooms_service.modules.hotels.rooms.dto.hotel.HotelResponse;
import com.core.gateway.modules.rooms_service.modules.hotels.rooms.dto.hotel.DeleteHotelResponse;
import com.core.gateway.modules.rooms_service.modules.hotels.rooms.mappers.HotelGrpcMapper;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;

import jakarta.annotation.PreDestroy;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HotelGrpcClient {

    private static final Logger log =
            LoggerFactory.getLogger(HotelGrpcClient.class);

    private final ManagedChannel channel;
    private final HotelServiceGrpc.HotelServiceBlockingStub stub;

    public HotelGrpcClient(
            @Value("${rooms.grpc.host}") String host,
            @Value("${rooms.grpc.port}") int port
    ) {
        this.channel = ManagedChannelBuilder
                .forAddress(host, port)
                .usePlaintext()
                .build();

        this.stub = HotelServiceGrpc.newBlockingStub(channel);
    }

    public HotelResponse createHotel(CreateHotelRequest request) {

        log.info("Sending hotel creation request to Rooms service");

        var grpcRequest = HotelGrpcMapper.toGrpc(request);

        var grpcResponse = stub.createHotel(grpcRequest);

        log.info("Hotel created successfully. ID: {}", grpcResponse.getId());

        return HotelGrpcMapper.toResponse(grpcResponse);
    }

    public List<HotelResponse> findAllHotels() {

        log.info("Requesting all hotels from Rooms service");

        var grpcRequest =
                com.core.gateway.grpc.hotel.FindAllHotelsRequest
                        .getDefaultInstance();

        var grpcResponse = stub.findAllHotels(grpcRequest);

        return grpcResponse.getHotelsList()
                .stream()
                .map(HotelGrpcMapper::toResponse)
                .toList();
    }

    public HotelResponse findHotelById(String id) {

        log.info("Requesting hotel with ID: {}", id);

        var grpcRequest =
                com.core.gateway.grpc.hotel.FindHotelByIdRequest
                        .newBuilder()
                        .setId(id)
                        .build();

        var grpcResponse = stub.findHotelById(grpcRequest);

        return HotelGrpcMapper.toResponse(grpcResponse);
    }

    public HotelResponse updateHotel(
            String id,
            UpdateHotelRequest request
    ) {

        log.info("Sending update request for hotel ID: {}", id);

        var grpcRequest = HotelGrpcMapper.toGrpc(id, request);

        var grpcResponse = stub.updateHotel(grpcRequest);

        log.info("Hotel updated successfully. ID: {}", grpcResponse.getId());

        return HotelGrpcMapper.toResponse(grpcResponse);
    }

    public DeleteHotelResponse deleteHotel(String id) {

        log.info("Sending deletion request for hotel ID: {}", id);

        var grpcRequest =
                com.core.gateway.grpc.hotel.DeleteHotelRequest
                        .newBuilder()
                        .setId(id)
                        .build();

        var grpcResponse = stub.deleteHotel(grpcRequest);

        log.info("Hotel deleted successfully. ID: {}", grpcResponse.getId());

        return HotelGrpcMapper.toDeleteResponse(grpcResponse);
    }

    @PreDestroy
    public void shutdown() {
        channel.shutdown();
    }
}