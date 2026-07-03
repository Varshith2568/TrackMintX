package com.trackmintx.backend.dto;

import com.trackmintx.backend.enums.Category;
import java.time.LocalDate;
import org.springframework.data.jpa.repository.Query;

public class ExpenseResponseDTO {

    private Long id;
    private String description;
    private Double amount;
    private Category category;
    private LocalDate date;

    public ExpenseResponseDTO() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

}