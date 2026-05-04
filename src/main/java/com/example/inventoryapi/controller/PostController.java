package com.example.inventoryapi.controller;

import com.example.inventoryapi.entity.Post;
import com.example.inventoryapi.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
public class PostController {

    @Autowired
    private PostService postService;

    // GET /getPostsUploaded?page=0&size=20
    @GetMapping("/getPostsUploaded")
    public ResponseEntity<?> getPostsUploaded(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "3") int size
    ) {
        Page<Post> posts = postService.getPostsUploaded(page, size);

        Map<String, Object> response = new HashMap<>();
        response.put("status", "success");
        response.put("currentPage", posts.getNumber());
        response.put("totalPages", posts.getTotalPages());
        response.put("totalPosts", posts.getTotalElements());
        response.put("pageSize", posts.getSize());
        response.put("posts", posts.getContent());

        return ResponseEntity.ok(response);
    }

    // DELETE /getPostsUploaded/clearCache — clears in-memory cache
    @DeleteMapping("/getPostsUploaded/clearCache")
    public ResponseEntity<?> clearCache() {
        postService.clearCache();
        Map<String, String> response = new HashMap<>();
        response.put("status", "success");
        response.put("message", "Cache cleared successfully.");
        return ResponseEntity.ok(response);
    }
}
