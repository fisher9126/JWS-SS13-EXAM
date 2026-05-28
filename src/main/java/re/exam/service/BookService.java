package re.exam.service;

import re.exam.dto.BookRequestDTO;
import re.exam.entity.Book;

import java.util.List;
import java.util.Optional;

public interface BookService {
    Optional<Book> findById(Long id);
    List<Book> findAll();
    Book save(BookRequestDTO bookRequestDTO);
    Book putUpdate(Long id,BookRequestDTO bookRequestDTO);
    Book patchUpdate(Long id,BookRequestDTO bookRequestDTO);
    void delete(Long id);
}
