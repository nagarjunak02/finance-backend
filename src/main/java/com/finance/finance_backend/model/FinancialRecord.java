package com.finance.finance_backend.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotBlank;

@Entity
public class FinancialRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    private double amount;

    @NotBlank
    private String type; // income or expense

    @NotBlank
    private String category;

    private LocalDate date;

    private String notes;

    private Long userId;

    // Constructors
    public FinancialRecord() {}

    public FinancialRecord(double amount, String type, String category,
                           LocalDate date, String notes, Long userId) {
        this.amount = amount;
        this.type = type;
        this.category = category;
        this.date = date;
        this.notes = notes;
        this.userId = userId;
    }

    // Getters
    public Long getId() { return id; }
    public double getAmount() { return amount; }
    public String getType() { return type; }
    public String getCategory() { return category; }
    public LocalDate getDate() { return date; }
    public String getNotes() { return notes; }
    public Long getUserId() { return userId; }

    // Setters
    public void setAmount(double amount) { this.amount = amount; }
    public void setType(String type) { this.type = type; }
    public void setCategory(String category) { this.category = category; }
    public void setDate(LocalDate date) { this.date = date; }
    public void setNotes(String notes) { this.notes = notes; }
    public void setUserId(Long userId) { this.userId = userId; }
}