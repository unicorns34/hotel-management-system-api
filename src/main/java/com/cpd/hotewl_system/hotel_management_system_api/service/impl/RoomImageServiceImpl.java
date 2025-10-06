package com.cpd.hotewl_system.hotel_management_system_api.service.impl;

import com.cpd.hotewl_system.hotel_management_system_api.dto.request.RequestRoomDto;
import com.cpd.hotewl_system.hotel_management_system_api.dto.response.ResponseRoomImageDto;
import com.cpd.hotewl_system.hotel_management_system_api.dto.response.paginate.RoomImagePaginateResponseDto;
import com.cpd.hotewl_system.hotel_management_system_api.service.RoomImageService;
import org.springframework.stereotype.Service;

@Service
public class RoomImageServiceImpl implements RoomImageService {
    @Override
    public void create(RequestRoomDto dto) {

    }

    @Override
    public void update(String imageId, RequestRoomDto dto) {

    }

    @Override
    public void delete(String imageId) {

    }

    @Override
    public ResponseRoomImageDto findById(String imageId) {
        return null;
    }

    @Override
    public RoomImagePaginateResponseDto findAll(int page, int size, String roomId) {
        return null;
    }
}
