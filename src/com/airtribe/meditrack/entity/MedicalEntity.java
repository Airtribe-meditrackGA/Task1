package com.airtribe.meditrack.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Objects;

/**
 * MedicalEntity
 */
public abstract class MedicalEntity{

    private final String id;
    private LocalDateTime createdAt;

    public MedicalEntity(String id) {
        this.id = Objects.requireNonNull(id, "ID cannot be null");
        this.createdAt = LocalDateTime.now();
    }

    public String getId() {
        return id;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    
}