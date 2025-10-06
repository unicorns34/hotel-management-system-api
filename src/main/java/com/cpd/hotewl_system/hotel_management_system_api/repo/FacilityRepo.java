package com.cpd.hotewl_system.hotel_management_system_api.repo;

import com.cpd.hotewl_system.hotel_management_system_api.entity.Facility;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FacilityRepo extends JpaRepository<Facility,Long> {
}
