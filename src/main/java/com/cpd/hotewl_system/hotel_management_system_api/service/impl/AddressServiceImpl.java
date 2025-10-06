package com.cpd.hotewl_system.hotel_management_system_api.service.impl;

import com.cpd.hotewl_system.hotel_management_system_api.dto.request.RequestAddressDto;
import com.cpd.hotewl_system.hotel_management_system_api.dto.response.ResponseAddressDto;
import com.cpd.hotewl_system.hotel_management_system_api.service.AddressService;
import org.springframework.stereotype.Service;

@Service
public class AddressServiceImpl implements AddressService {
    @Override
    public void create(RequestAddressDto dto) {

    }

    @Override
    public void update(String addressId, RequestAddressDto dto) {

    }

    @Override
    public void delete(String addressId) {

    }

    @Override
    public ResponseAddressDto findById(String addressId) {
        return null;
    }

    @Override
    public ResponseAddressDto findByBranchId(String branchId) {
        return null;
    }
}
