package com.example.inventoryapi.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Table(name = "inventory")
@Data
public class Inventory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "purchase_dt", nullable = false)
    private LocalDate purchaseDt;

    @Column(nullable = false)
    private Double cost;

    @OneToOne(mappedBy = "inventory", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private InventoryDetails inventoryDetails;
}
