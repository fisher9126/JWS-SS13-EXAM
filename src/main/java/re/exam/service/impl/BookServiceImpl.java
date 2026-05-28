package re.exam.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import re.exam.dto.BookRequestDTO;
import re.exam.entity.Book;
import re.exam.exception.ResourceNotFoundException;
import re.exam.repository.IBookRepository;
import re.exam.service.BookService;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class BookServiceImpl implements BookService {

    private final IBookRepository bookRepository;

    @Override
    public Optional<Book> findById(Long id) {
        log.debug("findById - id: {}", id);
        try {
            Book book = bookRepository.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("Book not found"));
            log.info("findById - found: {}", book);
            return Optional.of(book);
        } catch (ResourceNotFoundException e) {
            log.error("findById - {}", e.getMessage());
            throw e;
        }
    }

    @Override
    public List<Book> findAll() {
        log.debug("findAll - no params");
        List<Book> books = bookRepository.findAll();
        log.info("findAll - total: {}", books.size());
        return books;
    }

    @Override
    public Book patchUpdate(Long id, BookRequestDTO bookRequestDTO) {
        log.debug("patchUpdate - id: {}, body: {}", id, bookRequestDTO);
        try {
            Book book = bookRepository.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("Book not found"));
            if (bookRequestDTO.getTitle() != null) {
                book.setTitle(bookRequestDTO.getTitle());
            }
            if (bookRequestDTO.getCategory() != null) {
                book.setCategory(bookRequestDTO.getCategory());
            }
            if (bookRequestDTO.getAuthor() != null) {
                book.setAuthor(bookRequestDTO.getAuthor());
            }
            if (bookRequestDTO.getQuantity() != null) {
                book.setQuantity(bookRequestDTO.getQuantity());
            }
            Book saved = bookRepository.save(book);
            log.info("patchUpdate - updated: {}", saved);
            return saved;
        } catch (ResourceNotFoundException e) {
            log.error("patchUpdate - {}", e.getMessage());
            throw e;
        }
    }

    @Override
    public Book putUpdate(Long id, BookRequestDTO bookRequestDTO) {
        log.debug("putUpdate - id: {}, body: {}", id, bookRequestDTO);
        try {
            Book book = bookRepository.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("Book not found"));
            book.setTitle(bookRequestDTO.getTitle());
            book.setAuthor(bookRequestDTO.getAuthor());
            book.setCategory(bookRequestDTO.getCategory());
            book.setQuantity(bookRequestDTO.getQuantity());
            Book saved = bookRepository.save(book);
            log.info("putUpdate - updated: {}", saved);
            return saved;
        } catch (ResourceNotFoundException e) {
            log.error("putUpdate - {}", e.getMessage());
            throw e;
        }
    }

    @Override
    public Book save(BookRequestDTO bookRequestDTO) {
        log.debug("save - body: {}", bookRequestDTO);
        Book book = new Book();
        book.setTitle(bookRequestDTO.getTitle());
        book.setAuthor(bookRequestDTO.getAuthor());
        book.setCategory(bookRequestDTO.getCategory());
        book.setQuantity(bookRequestDTO.getQuantity());
        Book saved = bookRepository.save(book);
        log.info("save - created: {}", saved);
        return saved;
    }

    @Override
    public void delete(Long id) {
        log.debug("delete - id: {}", id);
        try {
            Book book = bookRepository.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("Book not found"));
            bookRepository.delete(book);
            log.info("delete - deleted id: {}", id);
        } catch (ResourceNotFoundException e) {
            log.error("delete - {}", e.getMessage());
            throw e;
        }
    }
}
