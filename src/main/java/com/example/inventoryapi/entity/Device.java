package com.example.inventoryapi.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "devices")
@Data
public class Device {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "device_ip")
    private String deviceIp;

    @Column(name = "device_details")
    private String deviceDetails;

    @Column(name = "config_changed")
    private Boolean configChanged;
}
