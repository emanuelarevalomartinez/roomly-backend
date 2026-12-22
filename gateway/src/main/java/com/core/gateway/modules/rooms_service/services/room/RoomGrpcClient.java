package com.core.gateway.modules.rooms_service.services.room;

import com.core.gateway.modules.rooms_service.dto.room.CreateRoomRequest;
import com.core.gateway.modules.rooms_service.dto.room.DeleteRoomResponse;
import com.core.gateway.modules.rooms_service.dto.room.RoomResponse;
import com.core.gateway.modules.rooms_service.dto.room.UpdateRoomRequest;

import java.util.List;

public interface RoomGrpcClient {
    RoomResponse createRoom(CreateRoomRequest request);
    List<RoomResponse> findAllRooms();
    RoomResponse findRoomById(String id);
    List<RoomResponse> findRoomsByHotel(String hotelId);
    List<RoomResponse> findRoomsByRoomType(String roomTypeId);
    RoomResponse updateRoom(String id, UpdateRoomRequest request);
    DeleteRoomResponse deleteRoom(String id);
}
