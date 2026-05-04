package com.example.inventoryapi.repository;

import com.example.inventoryapi.entity.Post;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PostRepository extends JpaRepository<Post, Long> {

    // Returns posts sorted by latest date first, paginated
    Page<Post> findAllByOrderByPostDtDesc(Pageable pageable);
}
