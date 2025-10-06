package com.cpd.hotewl_system.hotel_management_system_api.dto.request;

import lombok.*;

import java.math.BigDecimal;
import java.sql.Blob;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RequestHotelDto {
private String description;
private String hotelName;
private int starRating;
private BigDecimal startingFrom;
}
