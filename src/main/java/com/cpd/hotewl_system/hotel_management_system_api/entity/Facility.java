package com.cpd.hotewl_system.hotel_management_system_api.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="facility")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Facility {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 100,nullable=false, name="name")
    private String name;

    @ManyToOne
    @JoinColumn(name="room_id")
    private Room room;
}
