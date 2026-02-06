package com.cw14.library.dtos.publisher;

import jakarta.validation.constraints.NotBlank;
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
public class PublisherCreateDto {
    @NotBlank
    @Size(min = 1, max = 120)
    private String name;

    @Size(max = 255)
    @Pattern(regexp = ".*\\S.*", message = "must not be empty")
    private String address;
}
