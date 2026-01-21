package com.cw14.library.dtos.book;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class BookDto {
    private Long id;
    private String title;
    private String isbn;
    private String edition;
    private LocalDate publishedDate;
    private Integer stock;
    private String summary;
}
