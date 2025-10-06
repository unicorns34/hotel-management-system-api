package com.cpd.hotewl_system.hotel_management_system_api.dto.request;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RequestRoomDto {
    private int bedCount;
    private boolean availability;
    private BigDecimal price;
    private String roomNumber;
    private String roomType;
    private String branchId;
}
