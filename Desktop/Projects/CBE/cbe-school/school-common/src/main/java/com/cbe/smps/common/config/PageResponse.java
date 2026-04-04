package com.cbe.smps.common.config;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

/**
 * Generic pagination wrapper for API responses
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PageResponse<T> implements Serializable {

    private static final long serialVersionUID = 1L;

    private List<T> content;     // Data for current page
    private int pageNo;          // Current page number (0-based)
    private int pageSize;        // Page size
    private long totalElements;  // Total items in DB
    private int totalPages;      // Total pages
    private boolean last;        // Is this the last page?
}