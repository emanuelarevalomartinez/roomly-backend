package com.core.gateway.modules.rooms_service.modules.hotels.rooms.controllers.hotel;

import com.core.gateway.modules.rooms_service.modules.hotels.rooms.dto.hotel.CreateHotelRequest;
import com.core.gateway.modules.rooms_service.modules.hotels.rooms.dto.hotel.DeleteHotelResponse;
import com.core.gateway.modules.rooms_service.modules.hotels.rooms.dto.hotel.HotelResponse;
import com.core.gateway.modules.rooms_service.modules.hotels.rooms.dto.hotel.UpdateHotelRequest;
import com.core.gateway.modules.rooms_service.modules.hotels.rooms.services.hotel.HotelGrpcClient;

import jakarta.validation.Valid;

import lombok.AllArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/rooms_service/hotels")
@AllArgsConstructor
public class HotelController {

    private final HotelGrpcClient hotelGrpcClient;

    @PostMapping
    public ResponseEntity<HotelResponse> createHotel(
            @Valid @RequestBody CreateHotelRequest request
    ) {
        return ResponseEntity.status(HttpStatus.CREATED).body(hotelGrpcClient.createHotel(request));
    }

    @GetMapping
    public ResponseEntity<List<HotelResponse>> findAllHotels() {

        return ResponseEntity.ok(hotelGrpcClient.findAllHotels());
    }

    @GetMapping("/{id}")
    public ResponseEntity<HotelResponse> findHotelById(
            @PathVariable UUID id
    ) {
        return ResponseEntity.ok(hotelGrpcClient.findHotelById(id.toString()));
    }

    @PutMapping("/{id}")
    public ResponseEntity<HotelResponse> updateHotel(
            @PathVariable UUID id,
            @Valid @RequestBody UpdateHotelRequest request
    ) {
        return ResponseEntity.ok(hotelGrpcClient.updateHotel(id.toString(), request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<DeleteHotelResponse> deleteHotel(
            @PathVariable UUID id
    ) {
        return ResponseEntity.ok(hotelGrpcClient.deleteHotel(id.toString()));
    }
}