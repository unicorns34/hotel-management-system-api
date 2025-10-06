package com.cpd.hotewl_system.hotel_management_system_api.service;

import com.cpd.hotewl_system.hotel_management_system_api.dto.request.RequestBranchDto;
import com.cpd.hotewl_system.hotel_management_system_api.dto.response.ResponseBranchDto;
import com.cpd.hotewl_system.hotel_management_system_api.dto.response.paginate.BranchPaginateResponseDto;



public interface BranchService {
    public void create(RequestBranchDto dto);
    public void update(String branchId,RequestBranchDto dto);
    public void  delete(String branchId);
    public ResponseBranchDto findById(String branchId);
    public BranchPaginateResponseDto findAll(int page, int size, String searchText);
    public BranchPaginateResponseDto findAllByHotelId(int page, int size, String hotelId);
}
