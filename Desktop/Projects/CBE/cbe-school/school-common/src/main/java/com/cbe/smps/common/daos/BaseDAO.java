package com.cbe.smps.common.daos;

import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class BaseDAO {
    private String id;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public void setId(String id) {
        this.id = id;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
