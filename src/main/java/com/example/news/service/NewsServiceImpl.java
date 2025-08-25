package com.example.news.service;

import com.example.news.exception.NotFoundException;
import com.example.news.model.Category;
import com.example.news.model.News;
import com.example.news.repository.CategoryRepository;
import com.example.news.repository.NewsRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
public class NewsServiceImpl implements NewsService {
    private final NewsRepository newsRepo;
    private final CategoryRepository categoryRepo;

    public NewsServiceImpl(NewsRepository newsRepo, CategoryRepository categoryRepo) {
        this.newsRepo = newsRepo;
        this.categoryRepo = categoryRepo;
    }

    @Override
    public News getById(Long id) {
        return newsRepo.findById(id)
                .orElseThrow(() -> new NotFoundException("Новость с id " + id + " не найдена."));
    }

    @Override
    public List<News> getAll() {
        return newsRepo.findAll();
    }

    @Override
    public News create(News news) {
        if (news.getCategory() == null || news.getCategory().getId() == null) {
            throw new IllegalArgumentException("Category must be provided");
        }
        Category category = categoryRepo.findById(news.getCategory().getId())
                .orElseThrow(() -> new NotFoundException("Категория с id " + news.getCategory().getId() + " не найдена."));
        news.setCategory(category);
        if (news.getDate() == null) news.setDate(Instant.now());
        return newsRepo.save(news);
    }

    @Override
    public News update(News news) {
        getById(news.getId()); // check existence
        return create(news); // reuse validation
    }

    @Override
    public void deleteById(Long id) {
        if (!newsRepo.existsById(id)) {
            throw new NotFoundException("Новость с id " + id + " не найдена.");
        }
        newsRepo.deleteById(id);
    }

    public List<News> getByCategoryId(Long categoryId) {
        return newsRepo.findByCategoryId(categoryId);
    }
}