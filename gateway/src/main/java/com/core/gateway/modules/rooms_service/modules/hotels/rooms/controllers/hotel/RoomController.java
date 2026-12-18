package com.core.gateway.modules.rooms_service.modules.hotels.rooms.controllers.hotel;

import com.core.gateway.modules.rooms_service.modules.hotels.rooms.dto.room.CreateRoomRequest;
import com.core.gateway.modules.rooms_service.modules.hotels.rooms.dto.room.DeleteRoomResponse;
import com.core.gateway.modules.rooms_service.modules.hotels.rooms.dto.room.RoomResponse;
import com.core.gateway.modules.rooms_service.modules.hotels.rooms.dto.room.UpdateRoomRequest;
import com.core.gateway.modules.rooms_service.modules.hotels.rooms.services.room.RoomGrpcClient;

import jakarta.validation.Valid;

import lombok.AllArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rooms_service/room")
@AllArgsConstructor
public class RoomController {

    private final RoomGrpcClient roomGrpcClient;

    @PostMapping
    public ResponseEntity<RoomResponse> createRoom(
            @Valid @RequestBody CreateRoomRequest request
    ) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(roomGrpcClient.createRoom(request));
    }

    @GetMapping
    public ResponseEntity<List<RoomResponse>> findAllRooms() {
        return ResponseEntity.ok(roomGrpcClient.findAllRooms());
    }

    @GetMapping("/{id}")
    public ResponseEntity<RoomResponse> findRoomById(
            @PathVariable String id
    ) {
        return ResponseEntity.ok(roomGrpcClient.findRoomById(id));
    }

    @GetMapping("/hotel/{hotelId}")
    public ResponseEntity<List<RoomResponse>> findRoomsByHotel(
            @PathVariable String hotelId
    ) {
        return ResponseEntity.ok(roomGrpcClient.findRoomsByHotel(hotelId));
    }

    @GetMapping("/room_type/{roomTypeId}")
    public ResponseEntity<List<RoomResponse>> findRoomsByRoomType(
            @PathVariable String roomTypeId
    ) {
        return ResponseEntity.ok(roomGrpcClient.findRoomsByRoomType(roomTypeId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<RoomResponse> updateRoom(
            @PathVariable String id,
            @Valid @RequestBody UpdateRoomRequest request
    ) {
        return ResponseEntity.ok(roomGrpcClient.updateRoom(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<DeleteRoomResponse> deleteRoom(
            @PathVariable String id
    ) {
        return ResponseEntity.ok(roomGrpcClient.deleteRoom(id));
    }
}
