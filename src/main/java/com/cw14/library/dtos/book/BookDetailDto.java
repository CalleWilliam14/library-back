package com.cw14.library.dtos.book;

import java.time.LocalDate;
import java.util.List;

import com.cw14.library.dtos.author.AuthorDto;
import com.cw14.library.dtos.publisher.PublisherDto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class BookDetailDto {
    private Long id;
    private String title;
    private String isbn;
    private String edition;
    private LocalDate publishedDate;
    private Integer stock;
    private String summary;
    private List<AuthorDto> authors;
    private PublisherDto publisher;
}
