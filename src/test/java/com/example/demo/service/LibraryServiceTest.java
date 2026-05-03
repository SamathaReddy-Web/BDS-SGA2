package com.example.demo.service;

import com.example.demo.entity.Author;
import com.example.demo.entity.Book;
import com.example.demo.repository.AuthorRepository;
import com.example.demo.repository.BookRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class LibraryServiceTest {

    @Mock
    private BookRepository bookRepository;

    @Mock
    private AuthorRepository authorRepository;

    @InjectMocks
    private LibraryService libraryService;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testGetAllBooksWithAuthors() {
        // Arrange
        Author author = new Author("John Doe", "john@example.com");
        Book book = new Book("Book Title", "123", author);
        when(bookRepository.findAllBooksWithAuthor()).thenReturn(Arrays.asList(book));

        // Act
        List<Book> books = libraryService.getAllBooksWithAuthors();

        // Assert
        assertThat(books).hasSize(1);
        assertThat(books.get(0).getTitle()).isEqualTo("Book Title");
        verify(bookRepository, times(1)).findAllBooksWithAuthor();
    }

    @Test
    public void testSaveBook() {
        // Arrange
        Author author = new Author("John Doe", "john@example.com");
        Book bookToSave = new Book("Book Title", "123", author);
        when(bookRepository.save(any(Book.class))).thenReturn(bookToSave);

        // Act
        Book savedBook = libraryService.saveBook(bookToSave);

        // Assert
        assertThat(savedBook.getTitle()).isEqualTo("Book Title");
        verify(bookRepository, times(1)).save(bookToSave);
    }

    @Test
    public void testGetBookById() {
        // Arrange
        Author author = new Author("John Doe", "john@example.com");
        Book book = new Book("Book Title", "123", author);
        book.setId(1L);
        when(bookRepository.findById(1L)).thenReturn(Optional.of(book));

        // Act
        Optional<Book> retrievedBook = libraryService.getBookById(1L);

        // Assert
        assertThat(retrievedBook.isPresent()).isTrue();
        assertThat(retrievedBook.get().getId()).isEqualTo(1L);
    }
}
