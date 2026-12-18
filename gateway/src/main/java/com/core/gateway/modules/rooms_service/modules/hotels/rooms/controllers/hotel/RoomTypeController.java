package com.core.gateway.modules.rooms_service.modules.hotels.rooms.controllers.hotel;

import com.core.gateway.modules.rooms_service.modules.hotels.rooms.dto.room_type.CreateRoomTypeRequest;
import com.core.gateway.modules.rooms_service.modules.hotels.rooms.dto.room_type.DeleteRoomTypeResponse;
import com.core.gateway.modules.rooms_service.modules.hotels.rooms.dto.room_type.RoomTypeResponse;
import com.core.gateway.modules.rooms_service.modules.hotels.rooms.dto.room_type.UpdateRoomTypeRequest;
import com.core.gateway.modules.rooms_service.modules.hotels.rooms.services.room_type.RoomTypeGrpcClient;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rooms_service/room_type")
@AllArgsConstructor
public class RoomTypeController {

    private final RoomTypeGrpcClient roomTypeGrpcClient;

    @PostMapping
    public ResponseEntity<RoomTypeResponse> createRoomType(
            @Valid @RequestBody CreateRoomTypeRequest request
    ) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(roomTypeGrpcClient.createRoomType(request));
    }

    @GetMapping
    public ResponseEntity<List<RoomTypeResponse>> findAllRoomTypes() {
        return ResponseEntity.ok(roomTypeGrpcClient.findAllRoomTypes());
    }

    @GetMapping("/{id}")
    public ResponseEntity<RoomTypeResponse> findRoomTypeById(
            @PathVariable String id
    ) {
        return ResponseEntity.ok(roomTypeGrpcClient.findRoomTypeById(id));
    }

    @GetMapping("/hotel/{hotelId}")
    public ResponseEntity<List<RoomTypeResponse>> findRoomTypesByHotel(
            @PathVariable String hotelId
    ) {
        return ResponseEntity.ok(roomTypeGrpcClient.findRoomTypesByHotel(hotelId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<RoomTypeResponse> updateRoomType(
            @PathVariable String id,
            @Valid @RequestBody UpdateRoomTypeRequest request
    ) {
        return ResponseEntity.ok(roomTypeGrpcClient.updateRoomType(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<DeleteRoomTypeResponse> deleteRoomType(
            @PathVariable String id
    ) {
        return ResponseEntity.ok(roomTypeGrpcClient.deleteRoomType(id));
    }
}
