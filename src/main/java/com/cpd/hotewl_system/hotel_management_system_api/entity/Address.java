package com.cpd.hotewl_system.hotel_management_system_api.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "address")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Address {
    @Id
    @Column(name = "address_id", nullable = false)
    private String AddressId;

    @Column(name = "address_line", nullable = false)
    private String addressLine;

    @Column(name = "city", nullable = false)
    private String city;

    @Column(name = "country", nullable = false)
    private String country;

    @Column(name="longitude",nullable=false,length=250)
    private BigDecimal longitude;

    @Column(name="latitude",nullable=false,length=250)
    private BigDecimal latitude;

    @OneToOne
    @JoinColumn(name="branch_id")
    private Branch branch;


}
