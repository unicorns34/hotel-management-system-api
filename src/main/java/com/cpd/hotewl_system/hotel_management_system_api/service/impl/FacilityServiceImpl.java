package com.cpd.hotewl_system.hotel_management_system_api.service.impl;

import com.cpd.hotewl_system.hotel_management_system_api.dto.request.RequestFacilityDto;
import com.cpd.hotewl_system.hotel_management_system_api.dto.response.ResponseHotelDto;
import com.cpd.hotewl_system.hotel_management_system_api.dto.response.paginate.HotelPaginateResponseDto;
import com.cpd.hotewl_system.hotel_management_system_api.service.FacilityService;
import org.springframework.stereotype.Service;

@Service
public class FacilityServiceImpl implements FacilityService {
    @Override
    public void create(RequestFacilityDto dto) {

    }

    @Override
    public void update(String facilityId, RequestFacilityDto dto) {

    }

    @Override
    public void delete(String facilityId) {

    }

    @Override
    public ResponseHotelDto findById(String facilityId) {
        return null;
    }

    @Override
    public HotelPaginateResponseDto findAll(int page, int size, String roomId) {
        return null;
    }
}
