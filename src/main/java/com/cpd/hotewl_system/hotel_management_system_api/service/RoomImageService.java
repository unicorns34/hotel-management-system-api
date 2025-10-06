package com.cpd.hotewl_system.hotel_management_system_api.service;

import com.cpd.hotewl_system.hotel_management_system_api.dto.request.RequestHotelDto;
import com.cpd.hotewl_system.hotel_management_system_api.dto.request.RequestRoomDto;
import com.cpd.hotewl_system.hotel_management_system_api.dto.response.ResponseHotelDto;
import com.cpd.hotewl_system.hotel_management_system_api.dto.response.ResponseRoomImageDto;
import com.cpd.hotewl_system.hotel_management_system_api.dto.response.paginate.HotelPaginateResponseDto;
import com.cpd.hotewl_system.hotel_management_system_api.dto.response.paginate.RoomImagePaginateResponseDto;



public interface RoomImageService {
    public void create(RequestRoomDto dto);
    public void update(String imageId,RequestRoomDto dto);
    public void  delete(String imageId);
    public ResponseRoomImageDto findById(String imageId);
    public RoomImagePaginateResponseDto findAll(int page, int size, String roomId);
}
