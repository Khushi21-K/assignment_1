package com.example.inventoryapi.repository;

import com.example.inventoryapi.entity.Device;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DeviceRepository extends JpaRepository<Device, Long> {

    // Fetch all devices where config_changed = true
    List<Device> findByConfigChangedTrue();
}
