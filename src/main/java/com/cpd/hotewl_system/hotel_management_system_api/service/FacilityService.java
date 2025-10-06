package com.cpd.hotewl_system.hotel_management_system_api.service;

import com.cpd.hotewl_system.hotel_management_system_api.dto.request.RequestFacilityDto;
import com.cpd.hotewl_system.hotel_management_system_api.dto.request.RequestHotelDto;
import com.cpd.hotewl_system.hotel_management_system_api.dto.response.ResponseHotelDto;
import com.cpd.hotewl_system.hotel_management_system_api.dto.response.paginate.HotelPaginateResponseDto;



public interface FacilityService {
    public void create(RequestFacilityDto dto);
    public void update(String facilityId,RequestFacilityDto dto);
    public void  delete(String facilityId);
    public ResponseHotelDto findById(String facilityId);
    public HotelPaginateResponseDto findAll(int page, int size, String roomId);
}
