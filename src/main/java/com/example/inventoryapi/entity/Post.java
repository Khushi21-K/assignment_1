package com.example.inventoryapi.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "posts")
@Data
public class Post {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "post_by")
    private String postBy;

    @Column(name = "post_dt")
    private LocalDateTime postDt;

    @Column(name = "post_details")
    private String postDetails;
}
