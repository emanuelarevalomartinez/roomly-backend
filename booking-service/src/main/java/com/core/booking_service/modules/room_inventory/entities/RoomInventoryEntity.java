package com.core.booking_service.modules.room_inventory.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.annotations.UuidGenerator;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(
        name = "room_inventory",
        uniqueConstraints = @UniqueConstraint(
                name = "uk_room_inventory_room_type_date",
                columnNames = {"room_type_id", "inventory_date"}
        )
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RoomInventoryEntity {

    @Id
    @UuidGenerator
    @Column(
            name = "id",
            nullable = false,
            updatable = false,
            columnDefinition = "UUID DEFAULT gen_random_uuid()"
    )
    private UUID uuid;

    @Column(name = "hotel_id", nullable = false, length = 36)
    private String hotelId;

    @Column(name = "room_type_id", nullable = false, length = 36)
    private String roomTypeId;

    @Column(name = "inventory_date", nullable = false)
    private LocalDate inventoryDate;

    @Column(name = "total_quantity", nullable = false)
    private Integer totalQuantity;

    @Column(name = "reserved_quantity", nullable = false)
    @Builder.Default
    private Integer reservedQuantity = 0;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    @Transient
    public int getAvailable() {
        return totalQuantity - reservedQuantity;
    }

    @PrePersist
    @PreUpdate
    private void validateQuantities() {
        if (reservedQuantity > totalQuantity) {
            throw new IllegalStateException(
                    "reserved_quantity (" + reservedQuantity +
                            ") cannot exceed total_quantity (" + totalQuantity + ")"
            );
        }
    }
}
