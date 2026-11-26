package com.example.md03.repository;

import com.example.md03.entity.Building;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BuildingRepository extends JpaRepository<Building, Long> {

    boolean existsByBuildingName(String buildingName);                 // kiem tra trung khi them

    boolean existsByBuildingNameAndIdNot(String buildingName, Long id); // kiem tra trung voi cca toa nha khac khi sua

    // tim tuong doi theo ten
    Page<Building> findByBuildingNameContainingIgnoreCase(String name, Pageable pageable);
}