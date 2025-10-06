package com.cpd.hotewl_system.hotel_management_system_api.service;

import com.cpd.hotewl_system.hotel_management_system_api.dto.request.RequestHotelDto;
import com.cpd.hotewl_system.hotel_management_system_api.dto.request.RequestRoomDto;
import com.cpd.hotewl_system.hotel_management_system_api.dto.response.ResponseHotelDto;
import com.cpd.hotewl_system.hotel_management_system_api.dto.response.paginate.HotelPaginateResponseDto;
import com.cpd.hotewl_system.hotel_management_system_api.dto.response.paginate.RoomPaginateResponseDto;


public interface RoomService {
    public void create(RequestRoomDto dto);
    public void update(String roomId,RequestRoomDto dto);
    public void  delete(String roomId);
    public ResponseHotelDto findById(String roomId);
    public RoomPaginateResponseDto findAll(int page, int size);
}
