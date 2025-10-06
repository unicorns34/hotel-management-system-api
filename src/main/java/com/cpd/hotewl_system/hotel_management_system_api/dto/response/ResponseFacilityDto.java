package com.cpd.hotewl_system.hotel_management_system_api.dto.response;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ResponseFacilityDto {
    private Long Id;
    private String name;
    private String description;
}
