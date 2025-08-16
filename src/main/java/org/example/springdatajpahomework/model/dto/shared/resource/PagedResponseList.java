package org.example.springdatajpahomework.model.dto.shared.resource;

import lombok.*;
import org.example.springdatajpahomework.model.entity.Customer;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.function.Function;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PagedResponseList<R> {
     private List<R> items;
     private  PaginationResponse pagination;

     public static <T,R> PagedResponseList<R> from(Page<T> page, Function<T,R> mapper) {
          return PagedResponseList.<R>builder()
                  .items(page.getContent().stream().map(mapper).toList())
                  .pagination(PaginationResponse.fromPage(page))
                  .build();
     }
}
