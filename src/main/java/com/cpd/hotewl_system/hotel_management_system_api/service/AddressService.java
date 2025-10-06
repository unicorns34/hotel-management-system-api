package com.cpd.hotewl_system.hotel_management_system_api.service;

import com.cpd.hotewl_system.hotel_management_system_api.dto.request.RequestAddressDto;
import com.cpd.hotewl_system.hotel_management_system_api.dto.response.ResponseAddressDto;
import com.cpd.hotewl_system.hotel_management_system_api.dto.response.paginate.AddressPaginateResponseDto;



public interface AddressService {
    public void create(RequestAddressDto dto);
    public void update(String addressId,RequestAddressDto dto);
    public void  delete(String addressId);
    public ResponseAddressDto findById(String addressId);
    public ResponseAddressDto findByBranchId(String branchId);
}
