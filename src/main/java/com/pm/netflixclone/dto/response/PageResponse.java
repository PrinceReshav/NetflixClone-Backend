package com.pm.netflixclone.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PageResponse<T> {  // <T> => type
    private List<T> content;  // for returning paged response to UI
    private long totalElements;
    private long totalPages;
    private int number;
    private int size;
}