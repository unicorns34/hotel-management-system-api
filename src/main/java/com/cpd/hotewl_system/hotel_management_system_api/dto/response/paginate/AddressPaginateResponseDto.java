package com.cpd.hotewl_system.hotel_management_system_api.dto.response.paginate;

import com.cpd.hotewl_system.hotel_management_system_api.dto.response.ResponseHotelDto;
import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AddressPaginateResponseDto {
    private List<ResponseHotelDto> dataList;
    private long dataCount;
}
