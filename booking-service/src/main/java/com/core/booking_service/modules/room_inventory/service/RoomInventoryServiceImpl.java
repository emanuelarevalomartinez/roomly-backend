package com.core.booking_service.modules.room_inventory.service;

import com.core.booking_service.modules.room_inventory.dto.*;
import com.core.booking_service.modules.room_inventory.entities.RoomInventoryEntity;
import com.core.booking_service.modules.room_inventory.mapper.RoomInventoryMapper;
import com.core.booking_service.modules.room_inventory.repository.RoomInventoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RoomInventoryServiceImpl implements RoomInventoryService {

    private final RoomInventoryRepository repository;

    @Override
    @Transactional
    public RoomInventoryResponse create(CreateRoomInventoryRequest request) {
        LocalDate date = LocalDate.parse(request.inventoryDate());

        if (repository.existsByRoomTypeIdAndInventoryDate(request.roomTypeId(), date)) {
            throw new IllegalArgumentException(
                    "Inventory already exists for roomTypeId " + request.roomTypeId()
                            + " on date " + request.inventoryDate());
        }

        RoomInventoryEntity entity = RoomInventoryMapper.toEntity(request);
        return RoomInventoryMapper.toResponse(repository.save(entity));
    }

    @Override
    @Transactional(readOnly = true)
    public List<RoomInventoryResponse> findAll() {
        return repository.findAll().stream()
                .map(RoomInventoryMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public RoomInventoryResponse findById(String id) {
        RoomInventoryEntity entity = repository.findById(UUID.fromString(id))
                .orElseThrow(() -> new IllegalArgumentException("Room inventory not found: " + id));
        return RoomInventoryMapper.toResponse(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public List<RoomInventoryResponse> findByHotelId(String hotelId) {
        return repository.findByHotelId(hotelId).stream()
                .map(RoomInventoryMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<RoomInventoryResponse> findByRoomTypeId(String roomTypeId) {
        return repository.findByRoomTypeId(roomTypeId).stream()
                .map(RoomInventoryMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public RoomInventoryResponse update(String id, UpdateRoomInventoryRequest request) {
        RoomInventoryEntity entity = repository.findById(UUID.fromString(id))
                .orElseThrow(() -> new IllegalArgumentException("Room inventory not found: " + id));

        RoomInventoryMapper.applyUpdate(entity, request);

        if (entity.getReservedQuantity() > entity.getTotalQuantity()) {
            throw new IllegalArgumentException(
                    "reservedQuantity cannot exceed totalQuantity");
        }

        return RoomInventoryMapper.toResponse(repository.save(entity));
    }

    @Override
    @Transactional
    public DeleteRoomInventoryResponse delete(String id) {
        UUID uuid = UUID.fromString(id);
        RoomInventoryEntity entity = repository.findById(uuid)
                .orElseThrow(() -> new IllegalArgumentException("Room inventory not found: " + id));
        repository.delete(entity);
        return RoomInventoryMapper.toDeleteResponse(entity);
    }
}
