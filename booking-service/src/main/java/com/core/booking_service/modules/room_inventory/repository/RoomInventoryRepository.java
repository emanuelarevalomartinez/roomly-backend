package com.core.booking_service.modules.room_inventory.repository;

import com.core.booking_service.modules.room_inventory.entities.RoomInventoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface RoomInventoryRepository extends JpaRepository<RoomInventoryEntity, UUID> {
    Optional<RoomInventoryEntity> findByRoomTypeIdAndInventoryDate(String roomTypeId, LocalDate inventoryDate);
    List<RoomInventoryEntity> findByHotelId(String hotelId);
    List<RoomInventoryEntity> findByRoomTypeId(String roomTypeId);
    List<RoomInventoryEntity> findByInventoryDate(LocalDate inventoryDate);
    List<RoomInventoryEntity> findByHotelIdAndInventoryDate(String hotelId, LocalDate inventoryDate);
    boolean existsByRoomTypeIdAndInventoryDate(String roomTypeId, LocalDate inventoryDate);
    @Modifying
    @Query("""
            UPDATE RoomInventoryEntity r
            SET r.reservedQuantity = r.reservedQuantity + :quantity
            WHERE r.uuid = :id
              AND r.reservedQuantity + :quantity <= r.totalQuantity
            """)
    int reserveQuantity(@Param("id") UUID id, @Param("quantity") int quantity);

}
