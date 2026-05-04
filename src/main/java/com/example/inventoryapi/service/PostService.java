package com.example.inventoryapi.service;

import com.example.inventoryapi.entity.Post;
import com.example.inventoryapi.repository.PostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class PostService {

    @Autowired
    private PostRepository postRepository;

    // In-memory cache — replaces Redis for this project
    // Key = "page_size", Value = Page result
    private final Map<String, Page<Post>> localCache = new HashMap<>();

    public Page<Post> getPostsUploaded(int page, int size) {

        // Build a unique cache key for each page+size combination
        String cacheKey = "posts_" + page + "_" + size;

        // Step 1: Check if result already exists in cache
        if (localCache.containsKey(cacheKey)) {
            System.out.println("[Cache HIT] Returning cached result for key: " + cacheKey);
            return localCache.get(cacheKey);
        }

        // Step 2: Cache miss — hit the database
        System.out.println("[Cache MISS] Fetching from database for key: " + cacheKey);
        Pageable pageable = PageRequest.of(page, size);
        Page<Post> result = postRepository.findAllByOrderByPostDtDesc(pageable);

        // Step 3: Store in cache for future requests
        localCache.put(cacheKey, result);

        return result;
    }

    // Call this if you want to clear cache manually (e.g. after new post is added)
    public void clearCache() {
        localCache.clear();
        System.out.println("[Cache] Cache cleared successfully.");
    }
}
