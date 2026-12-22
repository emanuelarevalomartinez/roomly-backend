package com.core.booking_service.modules.room_inventory.service;

import com.core.booking_service.modules.room_inventory.dto.*;

import java.util.List;

public interface RoomInventoryService {

    RoomInventoryResponse create(CreateRoomInventoryRequest request);

    List<RoomInventoryResponse> findAll();

    RoomInventoryResponse findById(String id);

    List<RoomInventoryResponse> findByHotelId(String hotelId);

    List<RoomInventoryResponse> findByRoomTypeId(String roomTypeId);

    RoomInventoryResponse update(String id, UpdateRoomInventoryRequest request);

    DeleteRoomInventoryResponse delete(String id);
}
