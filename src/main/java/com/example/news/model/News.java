package com.example.news.model;


import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;


import java.time.Instant;


@JsonInclude(JsonInclude.Include.NON_NULL)
public class News {
    private Long id;


    @NotBlank(message = "title must not be blank")
    @Size(max = 255, message = "title must be <= 255 characters")
    private String title;


    @NotBlank(message = "text must not be blank")
    private String text;


    /**
     * Дата/время публикации. Если в запросе не передана — сервер выставит текущий момент (UTC).
     */
    private Instant date;


    public News() {}


    public News(Long id, String title, String text, Instant date) {
        this.id = id;
        this.title = title;
        this.text = text;
        this.date = date;
    }


    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }


    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }


    public String getText() { return text; }
    public void setText(String text) { this.text = text; }


    public Instant getDate() { return date; }
    public void setDate(Instant date) { this.date = date; }
}