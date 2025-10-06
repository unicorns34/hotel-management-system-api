package com.cpd.hotewl_system.hotel_management_system_api.dto.response.paginate;

import com.cpd.hotewl_system.hotel_management_system_api.dto.response.ResponseRoomImageDto;
import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RoomImagePaginateResponseDto {
    private List<ResponseRoomImageDto> dataList;
    private long dataCount;
}
