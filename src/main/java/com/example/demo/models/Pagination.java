package com.example.demo.models;

import lombok.*;

@Data
@Getter
@Setter
@Builder
@AllArgsConstructor
public class Pagination {

    // offset based pagination attributes
    private final String totalRecords;
    private final String currPage;
    private final String totalPages;
    private final String nextPage;
    private final String prevPage;

    //cursor based pagination attributes
    //to-do....
}
