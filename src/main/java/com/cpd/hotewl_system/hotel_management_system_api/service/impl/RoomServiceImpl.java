package com.cpd.hotewl_system.hotel_management_system_api.service.impl;

import com.cpd.hotewl_system.hotel_management_system_api.dto.request.RequestRoomDto;
import com.cpd.hotewl_system.hotel_management_system_api.dto.response.ResponseHotelDto;
import com.cpd.hotewl_system.hotel_management_system_api.dto.response.paginate.RoomPaginateResponseDto;
import com.cpd.hotewl_system.hotel_management_system_api.service.RoomService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service

@RequiredArgsConstructor
public class RoomServiceImpl implements RoomService {


    @Override
    public void create(RequestRoomDto dto) {

    }

    @Override
    public void update(String roomId, RequestRoomDto dto) {

    }

    @Override
    public void delete(String roomId) {

    }

    @Override
    public ResponseHotelDto findById(String roomId) {
        return null;
    }

    @Override
    public RoomPaginateResponseDto findAll(int page, int size) {
        return null;
    }
}
