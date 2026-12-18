package com.core.gateway.modules.rooms_service.modules.hotels.rooms.services.room_type;

import com.core.gateway.modules.rooms_service.modules.hotels.rooms.dto.room_type.*;

import java.util.List;

public interface RoomTypeGrpcClient {
    RoomTypeResponse createRoomType(CreateRoomTypeRequest request);
    List<RoomTypeResponse> findAllRoomTypes();
    RoomTypeResponse findRoomTypeById(String id);
    List<RoomTypeResponse> findRoomTypesByHotel(String hotelId);
    RoomTypeResponse updateRoomType(String id, UpdateRoomTypeRequest request);
    DeleteRoomTypeResponse deleteRoomType(String id);
}
