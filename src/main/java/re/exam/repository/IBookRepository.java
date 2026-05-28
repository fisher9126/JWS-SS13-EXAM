package re.exam.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import re.exam.entity.Book;

public interface IBookRepository extends JpaRepository<Book, Long> {
}
