package com.example.news.service;


import com.example.news.exception.NotFoundException;
import com.example.news.model.News;
import org.springframework.stereotype.Service;


import java.time.Instant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicLong;


@Service
public class InMemoryNewsService implements NewsService {


    private final ConcurrentMap<Long, News> storage = new ConcurrentHashMap<>();
    private final AtomicLong seq = new AtomicLong(0);


    @Override
    public News getById(Long id) {
        News news = storage.get(id);
        if (news == null) {
            throw new NotFoundException("Новость с ID " + id + " не найдена.");
        }
        return news;
    }


    @Override
    public List<News> getAll() {
// Возвращаем копию списка, чтобы избежать гонок
        return Collections.unmodifiableList(new ArrayList<>(storage.values()));
    }


    @Override
    public News create(News news) {
        long id = seq.incrementAndGet();
        Instant when = news.getDate() != null ? news.getDate() : Instant.now();
        News toSave = new News(id, news.getTitle(), news.getText(), when);
        storage.put(id, toSave);
        return toSave;
    }


    @Override
    public News update(News news) {
        Objects.requireNonNull(news.getId(), "id must be provided for update");
        Long id = news.getId();
        News existing = storage.get(id);
        if (existing == null) {
            throw new NotFoundException("Новость с ID " + id + " не найдена.");
        }
        Instant when = news.getDate() != null ? news.getDate() : Instant.now();
        News updated = new News(id, news.getTitle(), news.getText(), when);
        storage.put(id, updated);
        return updated;
    }

    @Override
    public void deleteById(Long id) {
        News removed = storage.remove(id);
        if (removed == null) {
            throw new NotFoundException("Новость с ID " + id + " не найдена.");
        }
    }
}