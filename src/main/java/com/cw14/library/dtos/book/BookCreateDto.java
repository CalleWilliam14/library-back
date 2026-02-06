package com.cw14.library.dtos.book;

import java.time.LocalDate;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class BookCreateDto {
    @NotBlank
    @Size(min = 1, max = 255)
    private String title;

    @Size(max = 20)
    @Pattern(regexp = ".*\\S.*", message = "must not be empty")
    private String isbn;

    @Size(max = 50)
    @Pattern(regexp = ".*\\S.*", message = "must not be empty")
    private String edition;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate publishedDate;

    @Min(0)
    private Integer stock;

    @Pattern(regexp = ".*\\S.*", message = "must not be empty")
    private String summary;

    @NotEmpty
    private List<@Min(1L) Long> authorIds;

    @Min(1L)
    private Long publisherId;
}
