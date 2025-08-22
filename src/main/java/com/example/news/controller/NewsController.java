package com.example.news.controller;

import com.example.news.model.News;
import com.example.news.service.NewsService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController                   // Marks class as REST controller
@RequestMapping("/api/news")      // Base URL for all endpoints
public class NewsController {

    private final NewsService newsService; // dependency injected by Spring

    // Constructor-based dependency injection
    public NewsController(NewsService newsService) {
        this.newsService = newsService;
    }

    // GET /api/news/{id}
    @GetMapping("/{id}")
    public ResponseEntity<News> getById(@PathVariable Long id) {
        return ResponseEntity.ok(newsService.getById(id));
    }

    // GET /api/news
    @GetMapping
    public ResponseEntity<List<News>> getAll() {
        return ResponseEntity.ok(newsService.getAll());
    }

    // POST /api/news
    @PostMapping
    public ResponseEntity<News> create(@Valid @RequestBody News news) {
        News created = newsService.create(news);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    // PUT /api/news
    @PutMapping
    public ResponseEntity<News> update(@Valid @RequestBody News news) {
        News updated = newsService.update(news);
        return ResponseEntity.ok(updated);
    }

    // DELETE /api/news/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        newsService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
//