package com.core.gateway.modules.rooms_service.services.hotel;

import com.core.gateway.modules.rooms_service.dto.hotel.CreateHotelRequest;
import com.core.gateway.modules.rooms_service.dto.hotel.DeleteHotelResponse;
import com.core.gateway.modules.rooms_service.dto.hotel.HotelResponse;
import com.core.gateway.modules.rooms_service.dto.hotel.UpdateHotelRequest;

import java.util.List;

public interface HotelGrpcClient {
    HotelResponse createHotel(CreateHotelRequest request);
    List<HotelResponse> findAllHotels();
    HotelResponse findHotelById(String id);
    HotelResponse updateHotel(String id, UpdateHotelRequest request);
    DeleteHotelResponse deleteHotel(String id);
}