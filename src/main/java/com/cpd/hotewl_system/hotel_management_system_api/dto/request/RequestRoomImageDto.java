package com.cpd.hotewl_system.hotel_management_system_api.dto.request;

import lombok.*;
import org.springframework.web.multipart.MultipartFile;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RequestRoomImageDto {
    private int roomId;
    private MultipartFile file;
}
