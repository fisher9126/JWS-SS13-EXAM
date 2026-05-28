package re.exam.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import re.exam.dto.BookRequestDTO;
import re.exam.entity.Book;
import re.exam.exception.ResourceNotFoundException;
import re.exam.repository.IBookRepository;
import re.exam.service.impl.BookServiceImpl;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BookServiceTest {

    @Mock
    private IBookRepository bookRepository;

    @InjectMocks
    private BookServiceImpl bookService;

    @Test
    void getAllBooks_returnList() {
        Book book1 = new Book(1L, "Title 1", "Author 1", "Cat 1", 5.0);
        Book book2 = new Book(2L, "Title 2", "Author 2", "Cat 2", 3.0);
        when(bookRepository.findAll()).thenReturn(Arrays.asList(book1, book2));

        List<Book> result = bookService.findAll();

        assertEquals(2, result.size());
        verify(bookRepository, times(1)).findAll();
    }

    @Test
    void getBookById_found() {
        Book book = new Book(1L, "Title", "Author", "Category", 5.0);
        when(bookRepository.findById(1L)).thenReturn(Optional.of(book));

        Optional<Book> result = bookService.findById(1L);

        assertTrue(result.isPresent());
        assertEquals("Title", result.get().getTitle());
        verify(bookRepository, times(1)).findById(1L);
    }

    @Test
    void getBookById_notFound() {
        when(bookRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> bookService.findById(1L));
        verify(bookRepository, times(1)).findById(1L);
    }

    @Test
    void createBook_success() {
        BookRequestDTO dto = new BookRequestDTO("Title", "Author", "Category", 5.0);
        Book saved = new Book(1L, "Title", "Author", "Category", 5.0);
        when(bookRepository.save(any(Book.class))).thenReturn(saved);

        Book result = bookService.save(dto);

        assertNotNull(result);
        assertEquals("Title", result.getTitle());
        assertEquals(1L, result.getId());
        verify(bookRepository, times(1)).save(any(Book.class));
    }

    @Test
    void deleteBook_notFound() {
        when(bookRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> bookService.delete(1L));
        verify(bookRepository, never()).delete(any(Book.class));
    }
}

