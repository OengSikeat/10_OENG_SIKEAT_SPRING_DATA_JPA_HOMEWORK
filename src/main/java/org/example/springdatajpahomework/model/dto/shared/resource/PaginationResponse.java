package org.example.springdatajpahomework.model.dto.shared.resource;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;
import org.springframework.data.domain.Page;

@Setter
@Getter
@ToString
@JsonInclude(JsonInclude.Include.NON_NULL)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaginationResponse {
    private Integer currentPage;
    private Integer pageSize;
    private Integer totalPages;
    private Long totalElement;

    public static PaginationResponse fromPage(Page<?> page) {
        return PaginationResponse.builder()
                .currentPage(page.getNumber() + 1)
                .pageSize(page.getSize())
                .totalPages(page.getTotalPages())
                .totalElement(page.getTotalElements())
                .build();
    }
}

