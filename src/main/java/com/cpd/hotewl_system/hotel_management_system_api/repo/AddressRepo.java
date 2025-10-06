package com.cpd.hotewl_system.hotel_management_system_api.repo;

import com.cpd.hotewl_system.hotel_management_system_api.entity.Address;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AddressRepo extends JpaRepository<Address,String> {
}
