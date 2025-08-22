package pl.coderslab;

import java.util.List;
import java.util.Optional;

public interface BookService {
    List<Book> getBooks();

    Optional<Book> getBook(Long id);

    void addBook(Book book);

    void updateBook(Book book);

    void deleteBook(Long id);
}
