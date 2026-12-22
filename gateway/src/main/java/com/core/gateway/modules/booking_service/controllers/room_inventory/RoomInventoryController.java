package com.core.gateway.modules.booking_service.controllers.room_inventory;

import com.core.gateway.modules.booking_service.dto.room_inventory.*;
import com.core.gateway.modules.booking_service.services.room_inventory.RoomInventoryGrpcClient;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/booking_service/room_inventory")
@AllArgsConstructor
public class RoomInventoryController {

    private final RoomInventoryGrpcClient roomInventoryGrpcClient;

    @PostMapping
    public ResponseEntity<RoomInventoryResponse> createRoomInventory(
            @Valid @RequestBody CreateRoomInventoryRequest request
    ) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(roomInventoryGrpcClient.createRoomInventory(request));
    }

    @GetMapping
    public ResponseEntity<List<RoomInventoryResponse>> findAllRoomInventories(
            @RequestParam(required = false) String hotelId,
            @RequestParam(required = false) String roomTypeId
    ) {
        return ResponseEntity.ok(
                roomInventoryGrpcClient.findAllRoomInventories(hotelId, roomTypeId)
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<RoomInventoryResponse> findRoomInventoryById(
            @PathVariable String id
    ) {
        return ResponseEntity.ok(roomInventoryGrpcClient.findRoomInventoryById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<RoomInventoryResponse> updateRoomInventory(
            @PathVariable String id,
            @Valid @RequestBody UpdateRoomInventoryRequest request
    ) {
        return ResponseEntity.ok(roomInventoryGrpcClient.updateRoomInventory(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<DeleteRoomInventoryResponse> deleteRoomInventory(
            @PathVariable String id
    ) {
        return ResponseEntity.ok(roomInventoryGrpcClient.deleteRoomInventory(id));
    }
}
