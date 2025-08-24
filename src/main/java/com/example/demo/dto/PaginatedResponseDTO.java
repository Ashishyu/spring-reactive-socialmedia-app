package com.example.demo.dto;

import com.example.demo.models.Pagination;
import lombok.*;

import java.util.List;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaginatedResponseDTO<T> {

    private List<T> data;
    private Pagination pagination;

}
