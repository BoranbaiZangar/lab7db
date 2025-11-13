package com.example.lab7.service;

import com.example.lab7.dto.BookDto;
import com.example.lab7.entity.Book;
import com.example.lab7.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class BookService {

    private final BookRepository repository;

    public BookDto toDto(Book entity) {
        return BookDto.builder()
                .id(entity.getId())
                .isbn(entity.getIsbn())
                .title(entity.getTitle())
                .author(entity.getAuthor())
                .yearPublished(entity.getYearPublished())
                .build();
    }

    public Book toEntity(BookDto dto) {
        return Book.builder()
                .id(dto.getId())
                .isbn(dto.getIsbn())
                .title(dto.getTitle())
                .author(dto.getAuthor())
                .yearPublished(dto.getYearPublished())
                .build();
    }

    public List<BookDto> findAll() {
        return repository.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }
//Магамед ищет по ID
    public BookDto findById(Long id) {
        return repository.findById(id)
                .map(this::toDto)
                .orElseThrow(() -> new RuntimeException("Book not found: " + id));
    }
//Магамед создает
    public BookDto create(BookDto dto) {
        if (repository.findByIsbn(dto.getIsbn()).isPresent()) {
            throw new RuntimeException("ISBN already exists: " + dto.getIsbn());
        }
        Book entity = toEntity(dto);
        entity.setId(null);
        return toDto(repository.save(entity));
    }
//Магамед изменья
    public BookDto update(Long id, BookDto dto) {
        Book existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found: " + id));

        if (!existing.getIsbn().equals(dto.getIsbn()) &&
                repository.findByIsbn(dto.getIsbn()).isPresent()) {
            throw new RuntimeException("ISBN already exists: " + dto.getIsbn());
        }

        Book updated = toEntity(dto);
        updated.setId(id);
        return toDto(repository.save(updated));
    }
//Магамед удалид
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Book not found: " + id);
        }
        repository.deleteById(id);
    }
}