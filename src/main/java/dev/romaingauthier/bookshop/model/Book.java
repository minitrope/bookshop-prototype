package dev.romaingauthier.bookshop.model;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
public class Book {
    @Id
    @GeneratedValue
    private Long id;

    private String title;
    
    @Enumerated(EnumType.STRING)
    private Category category;

    private BigDecimal price;

    @Column(length = 1000)
    private String summary;

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public Book setTitle(String title) {
        this.title = title;
        return this;
    }
    
    public Category getCategory() {
        return category;
    }
    
    public Book setCategory(Category category) {
        this.category = category;
        return this;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public Book setPrice(BigDecimal price) {
        this.price = price;
        return this;
    }

    public String getSummary() {
        return summary;
    }

    public Book setSummary(String summary) {
        this.summary = summary;
        return this;
    }
}
