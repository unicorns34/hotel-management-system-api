package com.cpd.hotewl_system.hotel_management_system_api.service;

import com.cpd.hotewl_system.hotel_management_system_api.dto.request.RequestHotelDto;
import com.cpd.hotewl_system.hotel_management_system_api.dto.response.ResponseHotelDto;
import com.cpd.hotewl_system.hotel_management_system_api.dto.response.paginate.HotelPaginateResponseDto;

import java.sql.SQLException;


public interface HotelService {
    public void create(RequestHotelDto dto);
    public void update(String hotelId,RequestHotelDto dto) throws SQLException;
    public void  delete(String hotelId);
    public ResponseHotelDto findById(String hotelId) throws SQLException;
    public HotelPaginateResponseDto findAll(int page,int size,String searchText);
}
