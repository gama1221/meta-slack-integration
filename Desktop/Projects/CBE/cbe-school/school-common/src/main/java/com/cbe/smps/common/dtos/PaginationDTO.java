package com.cbe.smps.common.dtos;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.*;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({"pageNo", "pageSize", "totalPages", "totalElements", "content"})
public class PaginationDTO<D> {
    private int pageNo;
    private int pageSize;
    private int totalPages;
    private long totalElements;
    private List<D> content;
}
