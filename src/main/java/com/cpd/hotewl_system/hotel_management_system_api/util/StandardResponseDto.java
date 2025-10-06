package com.cpd.hotewl_system.hotel_management_system_api.util;


import lombok.*;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class StandardResponseDto {
    private int code;
    private String message;
    private Object data;
}
