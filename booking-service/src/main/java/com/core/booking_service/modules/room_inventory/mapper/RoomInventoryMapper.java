package com.core.booking_service.modules.room_inventory.mapper;

import com.core.booking_service.modules.room_inventory.dto.*;
import com.core.booking_service.modules.room_inventory.entities.RoomInventoryEntity;
import com.core.booking_service.modules.room_inventory.mock.MockIds;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class RoomInventoryMapper {

    private static final DateTimeFormatter ISO = DateTimeFormatter.ISO_LOCAL_DATE_TIME;

    // TODO cambiar esto por la implementacion real
/*    public static RoomInventoryEntity toEntity(CreateRoomInventoryRequest data) {
        return RoomInventoryEntity.builder()
                .hotelId(data.hotelId())
                .roomTypeId(data.roomTypeId())
                .inventoryDate(LocalDate.parse(data.inventoryDate()))
                .totalQuantity(data.totalQuantity())
                .reservedQuantity(data.reservedQuantity() != null ? data.reservedQuantity() : 0)
                .build();
    }*/

    public static RoomInventoryEntity toEntity(CreateRoomInventoryRequest data) {
        return RoomInventoryEntity.builder()
                .hotelId(MockIds.hotelId(data.hotelId()))
                .roomTypeId(MockIds.roomTypeId(data.roomTypeId()))
                .inventoryDate(LocalDate.parse(data.inventoryDate()))
                .totalQuantity(data.totalQuantity())
                .reservedQuantity(data.reservedQuantity() != null ? data.reservedQuantity() : 0)
                .build();
    }

    public static void applyUpdate(RoomInventoryEntity entity, UpdateRoomInventoryRequest data) {
        if (data.hotelId() != null) entity.setHotelId(data.hotelId());
        if (data.roomTypeId() != null) entity.setRoomTypeId(data.roomTypeId());
        if (data.inventoryDate() != null)
            entity.setInventoryDate(LocalDate.parse(data.inventoryDate()));
        if (data.totalQuantity() != null) entity.setTotalQuantity(data.totalQuantity());
        if (data.reservedQuantity() != null)
            entity.setReservedQuantity(data.reservedQuantity());
    }

    public static RoomInventoryResponse toResponse(RoomInventoryEntity doc) {
        return new RoomInventoryResponse(
                doc.getUuid().toString(),
                doc.getHotelId(),
                doc.getRoomTypeId(),
                doc.getInventoryDate().toString(),
                doc.getTotalQuantity(),
                doc.getReservedQuantity(),
                doc.getAvailable(),
                format(doc.getCreatedAt()),
                format(doc.getUpdatedAt())
        );
    }

    public static DeleteRoomInventoryResponse toDeleteResponse(RoomInventoryEntity doc) {
        return new DeleteRoomInventoryResponse(
                doc.getUuid().toString(),
                "Room inventory deleted successfully"
        );
    }

    private static String format(LocalDateTime dt) {
        return dt != null ? dt.format(ISO) : null;
    }
}
