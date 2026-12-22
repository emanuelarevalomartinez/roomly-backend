package com.core.gateway.modules.booking_service.services.room_inventory;


import com.core.gateway.modules.booking_service.dto.room_inventory.*;

import java.util.List;

public interface RoomInventoryGrpcClient {
    RoomInventoryResponse createRoomInventory(CreateRoomInventoryRequest request);
    List<RoomInventoryResponse> findAllRoomInventories(String hotelId, String roomTypeId);
    RoomInventoryResponse findRoomInventoryById(String id);
    RoomInventoryResponse updateRoomInventory(String id, UpdateRoomInventoryRequest request);
    DeleteRoomInventoryResponse deleteRoomInventory(String id);
}
