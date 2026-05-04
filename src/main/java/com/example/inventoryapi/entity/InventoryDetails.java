package com.example.inventoryapi.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "inventory_details")
@Data
public class InventoryDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "inventory_id", referencedColumnName = "id")
    private Inventory inventory;

    @Column(name = "inventory_details")
    private String inventoryDetails;
}
