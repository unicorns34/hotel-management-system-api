package com.cpd.hotewl_system.hotel_management_system_api.service.impl;

import com.cpd.hotewl_system.hotel_management_system_api.dto.request.RequestBranchDto;
import com.cpd.hotewl_system.hotel_management_system_api.dto.response.ResponseBranchDto;
import com.cpd.hotewl_system.hotel_management_system_api.dto.response.paginate.BranchPaginateResponseDto;
import com.cpd.hotewl_system.hotel_management_system_api.service.BranchService;
import org.springframework.stereotype.Service;

@Service
public class BranchServiceImpl implements BranchService {
    @Override
    public void create(RequestBranchDto dto) {

    }

    @Override
    public void update(String branchId, RequestBranchDto dto) {

    }

    @Override
    public void delete(String branchId) {

    }

    @Override
    public ResponseBranchDto findById(String branchId) {
        return null;
    }

    @Override
    public BranchPaginateResponseDto findAll(int page, int size, String searchText) {
        return null;
    }

    @Override
    public BranchPaginateResponseDto findAllByHotelId(int page, int size, String hotelId) {
        return null;
    }
}
