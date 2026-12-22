package com.core.gateway.modules.rooms_service.services.room_type;

import com.core.gateway.modules.rooms_service.dto.room_type.CreateRoomTypeRequest;
import com.core.gateway.modules.rooms_service.dto.room_type.DeleteRoomTypeResponse;
import com.core.gateway.modules.rooms_service.dto.room_type.RoomTypeResponse;
import com.core.gateway.modules.rooms_service.dto.room_type.UpdateRoomTypeRequest;

import java.util.List;

public interface RoomTypeGrpcClient {
    RoomTypeResponse createRoomType(CreateRoomTypeRequest request);
    List<RoomTypeResponse> findAllRoomTypes();
    RoomTypeResponse findRoomTypeById(String id);
    List<RoomTypeResponse> findRoomTypesByHotel(String hotelId);
    RoomTypeResponse updateRoomType(String id, UpdateRoomTypeRequest request);
    DeleteRoomTypeResponse deleteRoomType(String id);
}
