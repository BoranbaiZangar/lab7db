package com.example.lab7.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BookDto {

    private Long id;

    @NotBlank(message = "ISBN обязателен")
    @Pattern(regexp = "^\\d{3}-\\d{10}$", message = "ISBN должен быть в формате XXX-XXXXXXXXXX")
    private String isbn;

    @NotBlank(message = "Название обязательно")
    private String title;

    @NotBlank(message = "Автор обязателен")
    private String author;

    @Min(value = 1440, message = "Год не может быть раньше 1440")
    private Integer yearPublished;
}