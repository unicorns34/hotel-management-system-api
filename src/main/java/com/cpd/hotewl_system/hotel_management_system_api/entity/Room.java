package com.cpd.hotewl_system.hotel_management_system_api.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

@Entity
@Table(name="room")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Room {

    @Id
    @Column(name="room_id", length = 80)
    private String roomId;

    @Column(name="room_type", length = 80, nullable = false)
    private String roomType;

    @Column(name="bed_count")
    private int bed_count;

    @Column(name="roomNumber", length = 80)
    private String roomNumber;

    @Column(name="price")
    private BigDecimal price;

    @Column(name="availability")
    private boolean isAvailable;

    @ManyToOne
    @JoinColumn(name="branch_id")
    private Branch branch;

    @OneToMany(mappedBy = "room")
    private List<Facility> facilities;

    @OneToMany(mappedBy = "room")
    private List<RoomImage> roomImages;
}
