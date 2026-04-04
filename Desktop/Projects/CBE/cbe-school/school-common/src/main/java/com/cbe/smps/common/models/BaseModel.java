package com.cbe.smps.common.models;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * Base model class representing common attributes for entities.
 * <p>
 * This class provides the following properties:
 * <p>
 * - refId: Reference ID for the entity.
 * <p>
 * - createdAt: Date and time when the entity was created.
 * <p>
 * - updatedAt: Date and time when the entity was last updated.
 */
@Data
public class BaseModel {
    /**
     * Reference ID the entity.
     * -- GETTER --
     * Get the reference ID for the entity.
     */
    private String refId;
    /**
     * Date and time when the entity was created.
     * -- GETTER --
     * Get the date and time when the entity was created.
     */
    private LocalDateTime createdAt;
    /**
     * Date and time when the entity was last updated.
     * -- GETTER --
     * Get the date and time when the entity was last updated.
     */
    private LocalDateTime updatedAt;
}
